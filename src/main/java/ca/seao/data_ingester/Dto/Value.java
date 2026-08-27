package ca.seao.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Value
{
    @JsonProperty("amount")
	private Long amount;

    @JsonProperty("currency")
    private String currency;

    public Value()
    {
    }

    public Long getAmount()
    {
        return amount;
    }

    public String getCurrency()
    {
        return currency;
    }
    
    public void setAmount(float amount)
    {
		this.amount = Long.valueOf((int) (amount * 100)); // to get cents
	}

	public void setCurrency(String currency)
	{
		this.currency = currency;
	}
}