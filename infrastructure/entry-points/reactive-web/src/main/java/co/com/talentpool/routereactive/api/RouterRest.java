package co.com.talentpool.routereactive.api;

import co.com.talentpool.routereactive.api.common.AppConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST(AppConstants.API_V1_TECHNOLOGY), handler::saveTecnology)
                .andRoute(GET(AppConstants.API_V1_TECHNOLOGY_BY_ID), handler::getTechnologyById)
                .andRoute(POST(AppConstants.API_V1_CAPACITYTECHNOLOGY), handler::saveCapacityTechnology)
                .andRoute(GET(AppConstants.API_V1_CAPACITYTECHNOLOGY_BY_ID), handler::getCapacityTechnologiesByCapacityId);
    }
}
