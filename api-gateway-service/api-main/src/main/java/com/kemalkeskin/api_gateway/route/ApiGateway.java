package com.kemalkeskin.api_gateway.route;

import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

import java.net.URI;

import static org.springframework.cloud.gateway.server.mvc.filter.FilterFunctions.setPath;

@Configuration
public class ApiGateway {
/*
    @Bean
    public RouterFunction<ServerResponse> getApiGatewaySwaggerRoute() {
        return RouterFunctions.route(RequestPredicates.path("/aggregate/api-gateway/v3/api-docs"),
                req -> ServerResponse.ok().body("{\"openapi\":\"3.0.1\",\"info\":{\"title\":\"API Gateway\",\"version\":\"1.0.0\"},\"paths\":{}}"));
    }
*/
    @Bean
    public RouterFunction<ServerResponse>getCarService(){
        return GatewayRouterFunctions.route("car_service")
                .route(RequestPredicates.path("/api/cars/**"), HandlerFunctions.http("http://localhost:8081")).build();
    }

/*    @Bean
    public RouterFunction<ServerResponse> getCarServiceSwaggerRoute() {
        return GatewayRouterFunctions.route("car_service_swagger")
                .route(
                        RequestPredicates.path("/aggregate/car-service/v3/api-docs"),
                        HandlerFunctions.http("http://localhost:8081/api/cars/**")
                )
                .filter(setPath("/api-docs")) // isteğin path'ini /api-docs olarak Gateway'de ayarla
                .build();
    }*/

    @Bean
    public RouterFunction<ServerResponse>getCustomerService(){
        return GatewayRouterFunctions.route("customer_service")
                .route(RequestPredicates.path("/api/customers/**"), HandlerFunctions.http("http://localhost:8082")).build();
    }

     /*   @Bean
        public RouterFunction<ServerResponse> getCustomerServiceSwaggerRoute() {
            return RouterFunctions.route()
                    .GET("/aggregate/car-service/v3/api-docs", req ->
                            ServerResponse.temporaryRedirect(URI.create("http://localhost:8081/v3/api-docs")).build()
                    )
                    .build();
        }*/
    @Bean
    public RouterFunction<ServerResponse>getRentService(){
        return GatewayRouterFunctions.route("rent_service")
                .route(RequestPredicates.path("/api/rents/**"), HandlerFunctions.http("http://localhost:8084")).build();
    }

   /* @Bean
    public RouterFunction<ServerResponse> getRentServiceSwaggerRoute() {
        return GatewayRouterFunctions.route("rent_service_swagger")
                .route(
                        RequestPredicates.path("/aggregate/rent-service/v3/api-docs"),
                        HandlerFunctions.http("http://localhost:8084/api/rents/**")
                )
                .filter(setPath("/api-docs")) // isteğin path'ini /api-docs olarak Gateway'de ayarla
                .build();
    }*/

}
