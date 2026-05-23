package dio.budgeting.infra.http.res;


import dio.budgeting.application.output.TOutput;

public record TRes(String id, String category, String description, double amount) {
    public static TRes from(TOutput output) {
        return new TRes(output.id(), output.category(), output.description(), output.value());
    }
}