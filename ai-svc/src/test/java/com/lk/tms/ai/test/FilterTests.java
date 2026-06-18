package com.lk.tms.ai.test;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.lk.tms.ai.test.FilterTests.AndFilter.and;
import static com.lk.tms.ai.test.FilterTests.MustFilter.must;
import static com.lk.tms.ai.test.FilterTests.OrFilter.or;
import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
public class FilterTests {
    Gson gson = new GsonBuilder().create();

    @Test
    void testFilter() {
        OrFilter filter = or(must("isPublic", 1), and(must("userId", 10000), must("isPublic", 0)));
        String json = gson.toJson(filter);
        log.info("{}", json);
        assertThat(JsonParser.parseString(json)).isEqualTo(JsonParser.parseString("""
                 {
                    "conds":
                    [
                        {
                            "field": "isPublic",
                            "conds":
                            [
                                1
                            ],
                            "op": "must"
                        },
                        {
                            "conds":
                            [
                                {
                                    "field": "userId",
                                    "conds":
                                    [
                                        10000
                                    ],
                                    "op": "must"
                                },
                                {
                                    "field": "isPublic",
                                    "conds":
                                    [
                                        0
                                    ],
                                    "op": "must"
                                }
                            ],
                            "op": "and"
                        }
                    ],
                    "op": "or"
                }
                """));
    }

    public enum Op {
        @SerializedName("must")
        MUST,

        @SerializedName("and")
        AND,

        @SerializedName("or")
        OR
    }

    public static abstract class Filter {
        private final Op op;

        public Filter(Op op) {
            this.op = op;
        }
    }

    public static class MustFilter extends Filter {
        private final String field;
        private final List<Object> conds;

        private MustFilter(String field, Object... conds) {
            super(Op.MUST);
            this.conds = List.of(conds);
            this.field = field;
        }

        public static MustFilter must(String field, Object... conds) {
            return new MustFilter(field, conds);
        }
    }

    public static class AndFilter extends Filter {

        private final List<Filter> conds;

        public AndFilter(Filter... conds) {
            super(Op.AND);
            this.conds = List.of(conds);
        }

        public static AndFilter and(Filter... conds) {
            return new AndFilter(conds);
        }
    }

    public static class OrFilter extends Filter {
        private final List<Filter> conds;

        public OrFilter(Filter... conds) {
            super(Op.OR);
            this.conds = List.of(conds);
        }

        public static OrFilter or(Filter... conds) {
            return new OrFilter(conds);
        }
    }
}
