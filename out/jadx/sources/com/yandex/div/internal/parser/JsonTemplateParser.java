package com.yandex.div.internal.parser;

import com.yandex.div.internal.template.Field;
import com.yandex.div.internal.template.FieldKt;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JsonTemplateParser {

    /* JADX INFO: renamed from: a */
    private static final ValueValidator f135626a = new ValueValidator() { // from class: com.yandex.div.internal.parser.h
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return JsonTemplateParser.m123418b((String) obj);
        }
    };

    /* JADX INFO: renamed from: A */
    public static Field m123414A(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123442z(jSONObject, str, z2, field, function2, JsonParser.m123368f(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: B */
    public static String m123415B(JSONObject jSONObject, String str, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return (String) JsonParser.m123346D(jSONObject, '$' + str, f135626a, parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: C */
    public static Field m123416C(boolean z2, String str, Field field) {
        if (str != null) {
            return new Field.Reference(z2, str);
        }
        if (field != null) {
            return FieldKt.m123511a(field, z2);
        }
        if (z2) {
            return Field.INSTANCE.m123508a(z2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m123418b(String str) {
        return !str.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static Field m123419c(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        ExpressionList expressionListM123357O = JsonParser.m123357O(jSONObject, str, function1, listValidator, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
        if (expressionListM123357O != null) {
            return new Field.Value(z2, expressionListM123357O);
        }
        String strM123415B = m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment);
        if (strM123415B != null) {
            return new Field.Reference(z2, strM123415B);
        }
        return field != null ? FieldKt.m123511a(field, z2) : Field.INSTANCE.m123508a(z2);
    }

    /* JADX INFO: renamed from: d */
    public static Field m123420d(JSONObject jSONObject, String str, boolean z2, Field field, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123421e(jSONObject, str, z2, field, JsonParser.m123370h(), JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: e */
    public static Field m123421e(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        try {
            return new Field.Value(z2, JsonParser.m123378p(jSONObject, str, function1, valueValidator, parsingErrorLogger, parsingEnvironment));
        } catch (ParsingException e3) {
            JsonTemplateParserKt.m123443a(e3);
            Field fieldM123416C = m123416C(z2, m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment), field);
            if (fieldM123416C != null) {
                return fieldM123416C;
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: f */
    public static Field m123422f(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123421e(jSONObject, str, z2, field, function1, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: g */
    public static Field m123423g(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        try {
            return new Field.Value(z2, JsonParser.m123380r(jSONObject, str, function2, valueValidator, parsingErrorLogger, parsingEnvironment));
        } catch (ParsingException e3) {
            JsonTemplateParserKt.m123443a(e3);
            Field fieldM123416C = m123416C(z2, m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment), field);
            if (fieldM123416C != null) {
                return fieldM123416C;
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: h */
    public static Field m123424h(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123423g(jSONObject, str, z2, field, function2, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: i */
    public static Field m123425i(JSONObject jSONObject, String str, boolean z2, Field field, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123427k(jSONObject, str, z2, field, JsonParser.m123370h(), valueValidator, parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: j */
    public static Field m123426j(JSONObject jSONObject, String str, boolean z2, Field field, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123427k(jSONObject, str, z2, field, JsonParser.m123370h(), JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: k */
    public static Field m123427k(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        try {
            return new Field.Value(z2, JsonParser.m123384v(jSONObject, str, function1, valueValidator, parsingErrorLogger, parsingEnvironment, typeHelper));
        } catch (ParsingException e3) {
            JsonTemplateParserKt.m123443a(e3);
            Field fieldM123416C = m123416C(z2, m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment), field);
            if (fieldM123416C != null) {
                return fieldM123416C;
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: l */
    public static Field m123428l(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123427k(jSONObject, str, z2, field, function1, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: m */
    public static Field m123429m(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        try {
            return new Field.Value(z2, JsonParser.m123343A(jSONObject, str, function2, listValidator, valueValidator, parsingErrorLogger, parsingEnvironment));
        } catch (ParsingException e3) {
            JsonTemplateParserKt.m123443a(e3);
            Field fieldM123416C = m123416C(z2, m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment), field);
            if (fieldM123416C != null) {
                return fieldM123416C;
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: n */
    public static Field m123430n(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123429m(jSONObject, str, z2, field, function2, listValidator, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: o */
    public static Field m123431o(JSONObject jSONObject, String str, boolean z2, Field field, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123432p(jSONObject, str, z2, field, JsonParser.m123370h(), JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: p */
    public static Field m123432p(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        Object objM123348F = JsonParser.m123348F(jSONObject, str, function1, valueValidator, parsingErrorLogger, parsingEnvironment);
        if (objM123348F != null) {
            return new Field.Value(z2, objM123348F);
        }
        String strM123415B = m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment);
        if (strM123415B != null) {
            return new Field.Reference(z2, strM123415B);
        }
        return field != null ? FieldKt.m123511a(field, z2) : Field.INSTANCE.m123508a(z2);
    }

    /* JADX INFO: renamed from: q */
    public static Field m123433q(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123432p(jSONObject, str, z2, field, function1, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: r */
    public static Field m123434r(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        Object objM123350H = JsonParser.m123350H(jSONObject, str, function2, valueValidator, parsingErrorLogger, parsingEnvironment);
        if (objM123350H != null) {
            return new Field.Value(z2, objM123350H);
        }
        String strM123415B = m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment);
        if (strM123415B != null) {
            return new Field.Reference(z2, strM123415B);
        }
        return field != null ? FieldKt.m123511a(field, z2) : Field.INSTANCE.m123508a(z2);
    }

    /* JADX INFO: renamed from: s */
    public static Field m123435s(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123434r(jSONObject, str, z2, field, function2, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: t */
    public static Field m123436t(JSONObject jSONObject, String str, boolean z2, Field field, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123438v(jSONObject, str, z2, field, JsonParser.m123370h(), valueValidator, parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: u */
    public static Field m123437u(JSONObject jSONObject, String str, boolean z2, Field field, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123438v(jSONObject, str, z2, field, JsonParser.m123370h(), JsonParser.m123369g(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: v */
    public static Field m123438v(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        Expression expressionM123354L = JsonParser.m123354L(jSONObject, str, function1, valueValidator, parsingErrorLogger, parsingEnvironment, null, typeHelper);
        if (expressionM123354L != null) {
            return new Field.Value(z2, expressionM123354L);
        }
        String strM123415B = m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment);
        if (strM123415B != null) {
            return new Field.Reference(z2, strM123415B);
        }
        return field != null ? FieldKt.m123511a(field, z2) : Field.INSTANCE.m123508a(z2);
    }

    /* JADX INFO: renamed from: w */
    public static Field m123439w(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123438v(jSONObject, str, z2, field, function1, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: x */
    public static Field m123440x(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        List listM123358P = JsonParser.m123358P(jSONObject, str, function1, listValidator, valueValidator, parsingErrorLogger, parsingEnvironment);
        if (listM123358P != null) {
            return new Field.Value(z2, listM123358P);
        }
        String strM123415B = m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment);
        if (strM123415B != null) {
            return new Field.Reference(z2, strM123415B);
        }
        return field != null ? FieldKt.m123511a(field, z2) : Field.INSTANCE.m123508a(z2);
    }

    /* JADX INFO: renamed from: y */
    public static Field m123441y(JSONObject jSONObject, String str, boolean z2, Field field, Function1 function1, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123440x(jSONObject, str, z2, field, function1, listValidator, JsonParser.m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: z */
    public static Field m123442z(JSONObject jSONObject, String str, boolean z2, Field field, Function2 function2, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        List listM123361S = JsonParser.m123361S(jSONObject, str, function2, listValidator, parsingErrorLogger, parsingEnvironment);
        if (listM123361S != null) {
            return new Field.Value(z2, listM123361S);
        }
        String strM123415B = m123415B(jSONObject, str, parsingErrorLogger, parsingEnvironment);
        if (strM123415B != null) {
            return new Field.Reference(z2, strM123415B);
        }
        return field != null ? FieldKt.m123511a(field, z2) : Field.INSTANCE.m123508a(z2);
    }
}
