package ca.seao.data_ingester.Dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AmountValue
{
    @JsonProperty("amount")
	private BigDecimal amount;

    @JsonProperty("currency")
    private String currency;

    public AmountValue()
    {
    }

    public BigDecimal getAmount()
    {
        return amount;
    }

    public String getCurrency()
    {
        return currency;
    }
    
    public void setAmount(BigDecimal amount)
    {
		this.amount = amount; // to get cents
	}

	public void setCurrency(String currency)
	{
		this.currency = currency;
	}
}