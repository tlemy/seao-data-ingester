package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Value
{
    @JsonProperty("amount")
	private int amount;

    @JsonProperty("totalAmount")
    private Integer totalAmount;

    @JsonProperty("currency")
    private String currency;

    public Value()
    {
    }

    public int getAmount()
    {
        return amount;
    }

    public Integer getTotalAmount()
    {
        return totalAmount;
    }

    public String getCurrency()
    {
        return currency;
    }
    
    public void setAmount(int amount)
    {
		this.amount = amount;
	}

	public void setTotalAmount(Integer totalAmount)
	{
		this.totalAmount = totalAmount;
	}

	public void setCurrency(String currency)
	{
		this.currency = currency;
	}
}