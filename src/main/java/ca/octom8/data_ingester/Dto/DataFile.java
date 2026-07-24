package ca.octom8.data_ingester.Dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DataFile
{
	@JsonProperty("uri")
	private String uri;
	
	@JsonProperty("version")
	private String version;
	
	@JsonProperty("license")
	private String license;
	
	@JsonProperty("releases")
	private List<Release> releases;
	
	public DataFile()
	{
	}
	
	public String getUri()
	{
		return this.uri;
	}
	
	public String getVersion()
	{
		return this.version;
	}
	
	public String getLicense()
	{
		return this.license;
	}
	
	public List<Release> getReleases()
	{
		return releases;
	}
	
	public void setUri(String uri)
	{
		this.uri = uri;
	}

	public void setVersion(String version)
	{
		this.version = version;
	}

	public void setLicense(String license)
	{
		this.license = license;
	}

	public void setReleases(List<Release> releases)
	{
		this.releases = releases;
	}
}
