package com.lunchbox.storeapp.activity;

import static com.lunchbox.storeapp.utils.Utiles.updatestatus;

import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lunchbox.storeapp.R;
import com.lunchbox.storeapp.model.ProductDataItem;
import com.lunchbox.storeapp.model.RestResponse;
import com.lunchbox.storeapp.retrofit.APIClient;
import com.lunchbox.storeapp.retrofit.GetResult;
import com.lunchbox.storeapp.utils.CustPrograssbar;
import com.lunchbox.storeapp.utils.SessionManager;

import org.json.JSONException;
import org.json.JSONObject;

import butterknife.BindView;
import butterknife.ButterKnife;
import retrofit2.Call;

public class ProductActivity extends AppCompatActivity implements GetResult.MyListener {

    @BindView(R.id.txt_title)
    TextView txtTitle;
    @BindView(R.id.txt_disc)
    TextView txtDisc;
    @BindView(R.id.img_product)
    ImageView imgProduct;
    @BindView(R.id.img_isvage)
    ImageView imgIsvage;
    @BindView(R.id.package_lst)
    RecyclerView packageLst;


    ProductDataItem dataItem;
    SessionManager sessionManager;
    CustPrograssbar custPrograssbar;

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {// app icon in action bar clicked; go home
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);
        ButterKnife.bind(this);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Product Details");
        getSupportActionBar().setElevation(0f);
        custPrograssbar = new CustPrograssbar();
        sessionManager = new SessionManager(ProductActivity.this);

        dataItem = (ProductDataItem) getIntent().getParcelableExtra("MyClass");


        txtTitle.setText("" + dataItem.getProductName());
        txtDisc.setText(dataItem.getShortDesc());
        Glide.with(ProductActivity.this).load(APIClient.baseUrl + "/" + dataItem.getProductImage()).placeholder(R.drawable.slider).into(imgProduct);
        if (dataItem.getIsVeg().equalsIgnoreCase("0")) {
            imgIsvage.setImageDrawable(getResources().getDrawable(R.drawable.ic_nonveg));
        } else if (dataItem.getIsVeg().equalsIgnoreCase("1")) {

            imgIsvage.setImageDrawable(getResources().getDrawable(R.drawable.ic_veg));

        } else if (dataItem.getIsVeg().equalsIgnoreCase("2")) {
            imgIsvage.setImageDrawable(getResources().getDrawable(R.drawable.ic_egg));
        }

        LinearLayoutManager recyclerLayoutManager = new LinearLayoutManager(this);
        packageLst.setLayoutManager(recyclerLayoutManager);

        DividerItemDecoration dividerItemDecoration =
                new DividerItemDecoration(packageLst.getContext(),
                        recyclerLayoutManager.getOrientation());
        packageLst.addItemDecoration(dividerItemDecoration);




    }





    private void productstatus(String id, String status) {
        custPrograssbar.prograssCreate(this);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("id", id);
            jsonObject.put("status", status);
            JsonParser jsonParser = new JsonParser();
            Call<JsonObject> call = APIClient.getInterface().productStatus((JsonObject) jsonParser.parse(jsonObject.toString()));
            GetResult getResult = new GetResult();
            getResult.setMyListener(this);
            getResult.callForLogin(call, "1");

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void callback(JsonObject result, String callNo) {
        try {
            custPrograssbar.closePrograssBar();
            if (callNo.equalsIgnoreCase("1")) {
                Gson gson = new Gson();
                RestResponse response = gson.fromJson(result.toString(), RestResponse.class);

                if (response.getResult().equalsIgnoreCase("true")) {
                    Toast.makeText(ProductActivity.this, response.getResponseMsg(), Toast.LENGTH_LONG).show();
                    updatestatus = true;
                    finish();
                }
            }
        } catch (Exception e) {
            e.toString();
        }
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.product, menu);
        MenuItem item = menu.findItem(R.id.myswitch);
        item.setActionView(R.layout.switch_layout);
        Switch mySwitch = item.getActionView().findViewById(R.id.switchForActionBar);
        mySwitch.setChecked(dataItem.getProductStatus() != 0);
        mySwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // do something based on isChecked
            int a = 0;
            if (isChecked) {
                a = 1;
            } else {
                a = 0;
            }
            productstatus(dataItem.getId(), String.valueOf(a));
        });

        return true;
    }
}