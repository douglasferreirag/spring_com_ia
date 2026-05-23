package dio.budgeting.infra.http.req;

import dio.budgeting.application.input.PTInput;
import dio.budgeting.domain.Category;

public record TReq(String description, Category category, long amount) {
    public PTInput toInput() {
        return new PTInput(description, amount, category);
    }
}