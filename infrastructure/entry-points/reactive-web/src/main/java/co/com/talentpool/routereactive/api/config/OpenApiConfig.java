package co.com.talentpool.routereactive.api.config;

import co.com.talentpool.routereactive.api.common.AppConstants;
import co.com.talentpool.routereactive.api.dtos.request.CapacityRequest;
import co.com.talentpool.routereactive.api.dtos.request.TechnologyRequest;
import co.com.talentpool.routereactive.api.dtos.response.TechnologyResponse;
import co.com.talentpool.routereactive.api.dtos.response.ErrorResponse;
import co.com.talentpool.routereactive.api.dtos.response.BaseResponse;
import co.com.talentpool.routereactive.usecase.capacitytechnology.dto.CapacityResponse;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.*;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI().info(new Info().title("Tecnology API").version("v1"));
    }

    @Bean
    public GroupedOpenApi publicApi(OpenApiCustomizer customizer) {
        return GroupedOpenApi.builder()
                .group("public")
                .pathsToMatch(AppConstants.API_V1_BASE_PATH+"/**")
                .addOpenApiCustomizer(customizer)
                .build();
    }

    @Bean
    @Primary
    public OpenApiCustomizer customizer() {
        return openApi -> {
            openApi.getComponents()
                    .addSchemas("TecnologyRequest", new Schema<TechnologyRequest>()
                            .addProperty("name", new StringSchema().maxLength(50))
                            .addProperty("description", new StringSchema().maxLength(90)))
                    .addSchemas("TecnologyResponse", new Schema<TechnologyResponse>()
                            .addProperty("id", new IntegerSchema().format("int64"))
                            .addProperty("name", new StringSchema())
                            .addProperty("description", new StringSchema()))
                    .addSchemas("TecnologySuccessResponse", new Schema<BaseResponse<TechnologyResponse>>()
                            .addProperty("status", new IntegerSchema().format("int32"))
                            .addProperty("message", new StringSchema())
                            .addProperty("path", new StringSchema())
                            .addProperty("timestamp", new StringSchema().format("date-time"))
                            .addProperty("data", new Schema<>().$ref("#/components/schemas/TecnologyResponse")))
                    .addSchemas("ErrorResponse", new Schema<ErrorResponse>()
                            .addProperty("status", new IntegerSchema().format("int32"))
                            .addProperty("message", new StringSchema())
                            .addProperty("path", new StringSchema())
                            .addProperty("timestamp", new StringSchema().format("date-time")))
                    .addSchemas("CapacityRequest", new Schema<CapacityRequest>()
                            .addProperty("name", new StringSchema().maxLength(50))
                            .addProperty("description", new StringSchema().maxLength(90))
                            .addProperty("technologies", new ArraySchema().items(new IntegerSchema().format("int64"))))
                    .addSchemas("CapacityTechnologyResponse", new Schema<CapacityRequest>()
                            .addProperty("capacityId", new IntegerSchema().items(new IntegerSchema().format("int64")))
                            .addProperty("technologyId", new IntegerSchema().items(new IntegerSchema().format("int64"))))
                    .addSchemas("CapacityResponse", new Schema<CapacityResponse>()
                            .addProperty("idCapacity", new StringSchema().maxLength(50))
                            .addProperty("technologies", new ArraySchema()
                                    .items(new Schema<>().$ref("#/components/schemas/TecnologyResponse"))));

            PathItem saveTecnologyPath = new PathItem()
                    .post(new Operation()
                            .operationId("saveTecnology")
                            .tags(List.of("Tecnology"))
                            .summary("Create a new technology")
                            .requestBody(new RequestBody()
                                    .description("Tecnology payload")
                                    .required(true)
                                    .content(new Content().addMediaType("application/json",
                                            new io.swagger.v3.oas.models.media.MediaType()
                                                    .schema(new Schema<>().$ref("#/components/schemas/TecnologyRequest")))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Saved technology")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/TecnologySuccessResponse")))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Validation error")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            PathItem getTecnologyByIdPath = new PathItem()
                    .get(new Operation()
                            .operationId("getTecnologyById")
                            .tags(List.of("Tecnology"))
                            .summary("Get technology by ID")
                            .description("Retrieve a specific technology by its unique identifier")
                            .addParametersItem(new Parameter()
                                    .name("id")
                                    .in("path")
                                    .required(true)
                                    .description("Technology ID")
                                    .schema(new IntegerSchema().format("int64")))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Technology found successfully")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/TecnologySuccessResponse")))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Invalid technology ID format")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse")))))
                                    .addApiResponse("404", new ApiResponse()
                                            .description("Technology not found")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            PathItem saveCapacityTechnologyPath = new PathItem()
                    .post(new Operation()
                            .operationId("saveCapacityTechnology")
                            .tags(List.of("CapacityTechnology"))
                            .summary("Create a new CapacityTechnology")
                            .requestBody(new RequestBody()
                                    .description("CapacityTechnology payload")
                                    .required(true)
                                    .content(new Content().addMediaType("application/json",
                                            new io.swagger.v3.oas.models.media.MediaType()
                                                    .schema(new Schema<>().$ref("#/components/schemas/CapacityRequest")))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Saved CapacityTechnology")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/CapacityTechnologyResponse")))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Validation error")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            PathItem getCapacityTechnologyByID = new PathItem()
                    .get(new Operation()
                            .operationId("getCapacityTechnologyByID")
                            .tags(List.of("Tecnology"))
                            .summary("Get CapacityTechnology by ID")
                            .description("Retrieve an getCapacityTechnologyByID by its identifier Capacity ID")
                            .addParametersItem(new Parameter()
                                    .name("id")
                                    .in("path")
                                    .required(true)
                                    .description("Capacity ID")
                                    .schema(new IntegerSchema().format("int64")))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Capacity found successfully")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/CapacityResponse")))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Invalid technology ID format")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse")))))
                                    .addApiResponse("404", new ApiResponse()
                                            .description("Technology not found")
                                            .content(new Content().addMediaType("application/json",
                                                    new io.swagger.v3.oas.models.media.MediaType()
                                                            .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))))))
                    );

            openApi.path(AppConstants.API_V1_TECHNOLOGY, saveTecnologyPath);
            openApi.path(AppConstants.API_V1_TECHNOLOGY_BY_ID, getTecnologyByIdPath);
            openApi.path(AppConstants.API_V1_CAPACITYTECHNOLOGY, saveCapacityTechnologyPath);
            openApi.path(AppConstants.API_V1_CAPACITYTECHNOLOGY_BY_ID, getCapacityTechnologyByID);

        };
    }
}
