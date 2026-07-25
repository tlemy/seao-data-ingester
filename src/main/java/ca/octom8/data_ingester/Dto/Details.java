package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Details
{
	@JsonProperty("neq")
	private String neq;
	
	@JsonProperty("municipal")
	private String municipal;
	
	public Details()
	{
	}
	
	public String getNeq()
	{
		return neq;
	}

	public void setNeq(String neq)
	{
		this.neq = neq;
	}

	public String getMunicipal()
	{
		return municipal;
	}

	public void setMunicipal(String municipal)
	{
		this.municipal = municipal;
	}
}
