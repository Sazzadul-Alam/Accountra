package com.datasoft.mfs.oauth2resourceserver.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.HttpClient;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfiguration;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

@Slf4j
public class RestTemplateUtil {
    private static SSLSocketFactory sslSocketFactory;
    private static SSLContext sslContext;
    private static ClientHttpRequestFactory clientHttpRequestFactory;

    public static SSLSocketFactory getSSLSocketFactory() {
        if (sslSocketFactory != null) {
            return sslSocketFactory;
        }
        try {
            sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, getCustomTrustManagerFactory().getTrustManagers(), null);
            sslSocketFactory = sslContext.getSocketFactory();
            return sslSocketFactory;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (KeyManagementException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static TrustManagerFactory getCustomTrustManagerFactory() {
        try {
            KeyStore keyStore = KeyStore.getInstance("JKS");
            InputStream in = ResourceServerConfiguration.class.getClassLoader().getResourceAsStream("keystore/keystore.jks");
            keyStore.load(in, "Sebl123$".toCharArray());
            TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            factory.init(keyStore);
            return factory;
        } catch (IOException e) {
            e.printStackTrace();
        } catch (CertificateException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (KeyStoreException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static ClientHttpRequestFactory getClientHttpRequestFactory() {
        if (clientHttpRequestFactory != null) {
            return clientHttpRequestFactory;
        }
        HttpClient httpClient = HttpClientBuilder.create()
                .setSSLSocketFactory(new SSLConnectionSocketFactory(getSSLSocketFactory(), new NoopHostnameVerifier()))
                .setSSLContext(sslContext)
                .build();
        clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);
        return clientHttpRequestFactory;
    }
}
