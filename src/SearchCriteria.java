public class SearchCriteria {

    private String field;
    private String operator;
    private String value;
    private String secondValue;

    public SearchCriteria(
            String field,
            String operator,
            String value,
            String secondValue) {

        this.field = field;
        this.operator = operator;
        this.value = value;
        this.secondValue = secondValue;
    }

    public String getField() {
        return field;
    }

    public String getOperator() {
        return operator;
    }

    public String getValue() {
        return value;
    }

    public String getSecondValue() {
        return secondValue;
    }
}