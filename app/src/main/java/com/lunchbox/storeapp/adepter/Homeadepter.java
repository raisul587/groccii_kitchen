package com.lunchbox.storeapp.adepter;

import static com.lunchbox.storeapp.retrofit.APIClient.baseUrl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.lunchbox.storeapp.R;
import com.lunchbox.storeapp.model.StoreReportDataItem;
import com.lunchbox.storeapp.utils.SessionManager;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class Homeadepter extends RecyclerView.Adapter<Homeadepter.ViewHolder> {
    private List<StoreReportDataItem> dataItemList;
    Context mContext;
    SessionManager sessionManager;

    public Homeadepter(List<StoreReportDataItem> dataItemList, Context context) {
        this.dataItemList = dataItemList;
        mContext = context;
        sessionManager = new SessionManager(context);
    }

    @Override
    public Homeadepter.ViewHolder onCreateViewHolder(ViewGroup parent,
                                                     int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.home_item, parent, false);
        Homeadepter.ViewHolder viewHolder = new Homeadepter.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(Homeadepter.ViewHolder holder,
                                 int position) {

        StoreReportDataItem item = dataItemList.get(position);
        holder.txtTitle.setText("" + item.getTitle());
        Glide.with(mContext).load(baseUrl + item.getImgurl()).placeholder(R.drawable.ic_complet_order).into(holder.imgTop);
        if (dataItemList.size()-1 == position) {
            holder.txtVelues.setText("" + sessionManager.getStringData(SessionManager.curruncy) + item.getReportData());

        } else {
            holder.txtVelues.setText("" + item.getReportData());

        }

    }

    @Override
    public int getItemCount() {
        return dataItemList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        @BindView(R.id.txt_title)
        TextView txtTitle;
        @BindView(R.id.txt_velues)
        TextView txtVelues;

        @BindView(R.id.img_top)
        ImageView imgTop;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}