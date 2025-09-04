//package com.first.demo.config;
//
//import feign.Client;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import okhttp3.OkHttpClient;
//import org.springframework.boot.ssl.SslBundle;
//import org.springframework.boot.ssl.SslBundles;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import javax.net.ssl.SSLContext;
//import javax.net.ssl.TrustManager;
//import javax.net.ssl.TrustManagerFactory;
//import javax.net.ssl.X509TrustManager;
//import java.security.KeyManagementException;
//import java.security.KeyStoreException;
//import java.security.NoSuchAlgorithmException;
//
//@Slf4j
//@Configuration
//@RequiredArgsConstructor
//public class FeignConfig {
//
//
//    private final SslBundles sslBundles;
//
//
//    @Bean
//    public Client feignClient(OkHttpClient okHttpClient) {
//        return new feign.okhttp.OkHttpClient(okHttpClient);
//    }
//
//    @Bean
//    public OkHttpClient okHttpClient() {
//        SslBundle sslBundle = sslBundles.getBundle("v360-client");
//
//        SSLContext sslContext = sslBundle.createSslContext();
//        try {
//            sslContext.init(sslBundle.getManagers().getKeyManagers(),
//                    sslBundle.getManagers().getTrustManagers(),
//                    new java.security.SecureRandom());
//            TrustManagerFactory tmf509 = TrustManagerFactory.getInstance("X509");
//            tmf509.init(sslBundle.getStores().getKeyStore());
//            TrustManager[] tms = tmf509.getTrustManagers();
//            X509TrustManager tm509 = null;
//
//            for (TrustManager tm : tms) {
//                if (tm instanceof X509TrustManager) {
//                    tm509 = (X509TrustManager) tm;
//                    break;
//                }
//            }
//
//            return new OkHttpClient.Builder()
//                    .sslSocketFactory(sslContext.getSocketFactory(), tm509)
//                    .build();
//        } catch (KeyManagementException | NoSuchAlgorithmException | KeyStoreException e) {
//            throw new RuntimeException(e);
//        }
//
//    }
//
//
//}