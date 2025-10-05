package com.lunchbox.storeapp.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Product{

	@SerializedName("ResponseCode")
	private String responseCode;

	@SerializedName("ResponseMsg")
	private String responseMsg;

	@SerializedName("product_data")
	private List<ProductDataItem> productData;

	@SerializedName("Result")
	private String result;

	public void setResponseCode(String responseCode){
		this.responseCode = responseCode;
	}

	public String getResponseCode(){
		return responseCode;
	}

	public void setResponseMsg(String responseMsg){
		this.responseMsg = responseMsg;
	}

	public String getResponseMsg(){
		return responseMsg;
	}

	public void setProductData(List<ProductDataItem> productData){
		this.productData = productData;
	}

	public List<ProductDataItem> getProductData(){
		return productData;
	}

	public void setResult(String result){
		this.result = result;
	}

	public String getResult(){
		return result;
	}
}