package com.java11;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class HttpClientUtil {
	//Restcall
	//HTTP1     HTTP2
	//slow      fast
	//text only  all types
	//sync       async
	
	public static void main(String[] args) throws IOException, InterruptedException, URISyntaxException {
		
		HttpClient httpClient = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder(new URI("")).GET().
				header("Content-Type", "application/json").build();
		request = HttpRequest.newBuilder(new URI("")).POST(BodyPublishers.ofString("")).
				header("Content-Type", "application/json").build();
		
		
		HttpResponse<String>  res =httpClient.send(request, BodyHandlers.ofString());
		System.out.println(res.statusCode());
		System.out.println(res.body());
		System.out.println(res.headers().map());
		
		//async	
	}
	
	public void asyncHttpClient() throws URISyntaxException, InterruptedException, ExecutionException {
		
		HttpClient httpClient = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder(new URI("")).GET().
				header("Content-Type", "application/json").build();
		request = HttpRequest.newBuilder(new URI("")).POST(BodyPublishers.ofString("")).
				header("Content-Type", "application/json").build();
		
		 CompletableFuture<HttpResponse<String>> res = httpClient.sendAsync(request, BodyHandlers.ofString());
		 
		 res.thenAccept(a -> {
			 System.out.println(a.statusCode());
			System.out.println(a.body());
			System.out.println(a.headers().map());
		 });
		 
   }

}
