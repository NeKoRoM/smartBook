package com.yandex.div.internal.parser;

import com.json.C14170v8;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.ParsingExceptionKt;
import com.yandex.div.json.expressions.ConstantExpressionList;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionList;
import com.yandex.div.json.expressions.MutableExpressionList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class JsonParser {

    /* JADX INFO: renamed from: a */
    private static final ValueValidator f135584a = new ValueValidator() { // from class: com.yandex.div.internal.parser.a
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return JsonParser.m123371i(obj);
        }
    };

    /* JADX INFO: renamed from: b */
    private static final ValueValidator f135585b = new ValueValidator() { // from class: com.yandex.div.internal.parser.b
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return JsonParser.m123372j((String) obj);
        }
    };

    /* JADX INFO: renamed from: c */
    private static final ListValidator f135586c = new ListValidator() { // from class: com.yandex.div.internal.parser.c
        @Override // com.yandex.div.internal.parser.ListValidator
        public final boolean isValid(List list) {
            return JsonParser.m123373k(list);
        }
    };

    /* JADX INFO: renamed from: d */
    private static final Function1 f135587d = new Function1() { // from class: com.yandex.div.internal.parser.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return JsonParser.m123374l(obj);
        }
    };

    /* JADX INFO: renamed from: e */
    private static final ExpressionList f135588e = new ConstantExpressionList(Collections.emptyList());

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    interface ErrorHandler {

        /* JADX INFO: renamed from: a */
        public static final ErrorHandler f135589a = new ErrorHandler() { // from class: com.yandex.div.internal.parser.e
            @Override // com.yandex.div.internal.parser.JsonParser.ErrorHandler
            /* JADX INFO: renamed from: a */
            public final void mo123389a(ParsingException parsingException) {
                AbstractC19036g.m123490a(parsingException);
            }
        };

        /* JADX INFO: renamed from: b */
        public static final ErrorHandler f135590b = new ErrorHandler() { // from class: com.yandex.div.internal.parser.f
            @Override // com.yandex.div.internal.parser.JsonParser.ErrorHandler
            /* JADX INFO: renamed from: a */
            public final void mo123389a(ParsingException parsingException) {
                AbstractC19036g.m123491b(parsingException);
            }
        };

        /* JADX INFO: renamed from: a */
        void mo123389a(ParsingException parsingException);
    }

    /* JADX INFO: renamed from: A */
    public static List m123343A(JSONObject jSONObject, String str, Function2 function2, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            throw ParsingExceptionKt.m124156l(jSONObject, str);
        }
        int length = jSONArrayOptJSONArray.length();
        if (length == 0) {
            List listEmptyList = Collections.emptyList();
            try {
                if (!listValidator.isValid(listEmptyList)) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, listEmptyList));
                }
                return listEmptyList;
            } catch (ClassCastException unused) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, listEmptyList));
                return listEmptyList;
            }
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObject2 = (JSONObject) m123375m(jSONArrayOptJSONArray.optJSONObject(i3));
            if (jSONObject2 != null) {
                try {
                    Object objInvoke = function2.invoke(parsingEnvironment, jSONObject2);
                    if (objInvoke != null) {
                        try {
                            if (valueValidator.mo123489a(objInvoke)) {
                                arrayList.add(objInvoke);
                            } else {
                                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124150f(jSONArrayOptJSONArray, str, i3, objInvoke));
                            }
                        } catch (ClassCastException unused2) {
                            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objInvoke));
                        }
                    }
                } catch (ClassCastException unused3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, jSONObject2));
                } catch (Exception e3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124151g(jSONArrayOptJSONArray, str, i3, jSONObject2, e3));
                }
            }
        }
        try {
            if (listValidator.isValid(arrayList)) {
                return arrayList;
            }
            throw ParsingExceptionKt.m124152h(jSONObject, str, arrayList);
        } catch (ClassCastException unused4) {
            throw ParsingExceptionKt.m124167w(jSONObject, str, arrayList);
        }
    }

    /* JADX INFO: renamed from: B */
    public static List m123344B(JSONObject jSONObject, String str, Function2 function2, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123343A(jSONObject, str, function2, listValidator, m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: C */
    public static JSONSerializable m123345C(JSONObject jSONObject, String str, Function2 function2, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        try {
            return (JSONSerializable) function2.invoke(parsingEnvironment, jSONObjectOptJSONObject);
        } catch (ParsingException e3) {
            parsingErrorLogger.mo123477a(e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public static Object m123346D(JSONObject jSONObject, String str, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123348F(jSONObject, str, m123370h(), valueValidator, parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: E */
    public static Object m123347E(JSONObject jSONObject, String str, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123348F(jSONObject, str, m123370h(), m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: F */
    public static Object m123348F(JSONObject jSONObject, String str, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        Object objM123376n = m123376n(jSONObject, str);
        if (objM123376n == null) {
            return null;
        }
        try {
            Object objInvoke = function1.invoke(objM123376n);
            if (objInvoke == null) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, objM123376n));
                return null;
            }
            try {
                if (valueValidator.mo123489a(objInvoke)) {
                    return objInvoke;
                }
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, objM123376n));
                return null;
            } catch (ClassCastException unused) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, objM123376n));
                return null;
            }
        } catch (ClassCastException unused2) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, objM123376n));
            return null;
        } catch (Exception e3) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124153i(jSONObject, str, objM123376n, e3));
            return null;
        }
    }

    /* JADX INFO: renamed from: G */
    public static Object m123349G(JSONObject jSONObject, String str, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123348F(jSONObject, str, function1, m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: H */
    public static Object m123350H(JSONObject jSONObject, String str, Function2 function2, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        try {
            Object objInvoke = function2.invoke(parsingEnvironment, jSONObjectOptJSONObject);
            if (objInvoke == null) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, jSONObjectOptJSONObject));
                return null;
            }
            try {
                if (valueValidator.mo123489a(objInvoke)) {
                    return objInvoke;
                }
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, jSONObjectOptJSONObject));
                return null;
            } catch (ClassCastException unused) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, jSONObjectOptJSONObject));
                return null;
            }
        } catch (ClassCastException unused2) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, jSONObjectOptJSONObject));
            return null;
        } catch (Exception e3) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124153i(jSONObject, str, jSONObjectOptJSONObject, e3));
            return null;
        }
    }

    /* JADX INFO: renamed from: I */
    public static Expression m123351I(JSONObject jSONObject, String str, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, Expression expression, TypeHelper typeHelper) {
        return m123354L(jSONObject, str, m123370h(), valueValidator, parsingErrorLogger, parsingEnvironment, expression, typeHelper);
    }

    /* JADX INFO: renamed from: J */
    public static Expression m123352J(JSONObject jSONObject, String str, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123353K(jSONObject, str, m123370h(), f135585b, parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: K */
    public static Expression m123353K(JSONObject jSONObject, String str, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123354L(jSONObject, str, function1, valueValidator, parsingErrorLogger, parsingEnvironment, null, typeHelper);
    }

    /* JADX INFO: renamed from: L */
    public static Expression m123354L(JSONObject jSONObject, String str, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, Expression expression, TypeHelper typeHelper) {
        Object objM123376n = m123376n(jSONObject, str);
        if (objM123376n == null) {
            return null;
        }
        if (Expression.m124183e(objM123376n)) {
            return new Expression.MutableExpression(str, objM123376n.toString(), function1, valueValidator, parsingErrorLogger, typeHelper, expression);
        }
        try {
            Object objInvoke = function1.invoke(objM123376n);
            if (objInvoke == null) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, objM123376n));
                return null;
            }
            if (!typeHelper.mo123480b(objInvoke)) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, objM123376n));
                return null;
            }
            try {
                if (valueValidator.mo123489a(objInvoke)) {
                    return Expression.m124182b(objInvoke);
                }
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, objM123376n));
                return null;
            } catch (ClassCastException unused) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, objM123376n));
                return null;
            }
        } catch (ClassCastException unused2) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, objM123376n));
            return null;
        } catch (Exception e3) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124153i(jSONObject, str, objM123376n, e3));
            return null;
        }
    }

    /* JADX INFO: renamed from: M */
    public static Expression m123355M(JSONObject jSONObject, String str, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123353K(jSONObject, str, function1, m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: N */
    public static Expression m123356N(JSONObject jSONObject, String str, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, Expression expression, TypeHelper typeHelper) {
        return m123354L(jSONObject, str, function1, m123367e(), parsingErrorLogger, parsingEnvironment, expression, typeHelper);
    }

    /* JADX INFO: renamed from: O */
    public static ExpressionList m123357O(JSONObject jSONObject, String str, Function1 function1, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123387y(jSONObject, str, function1, listValidator, valueValidator, parsingErrorLogger, parsingEnvironment, typeHelper, ErrorHandler.f135590b);
    }

    /* JADX INFO: renamed from: P */
    public static List m123358P(JSONObject jSONObject, String str, Function1 function1, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        if (length == 0) {
            List listEmptyList = Collections.emptyList();
            try {
                if (listValidator.isValid(listEmptyList)) {
                    return listEmptyList;
                }
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, listEmptyList));
                return null;
            } catch (ClassCastException unused) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, listEmptyList));
                return null;
            }
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            Object objOpt = jSONArrayOptJSONArray.opt(i3);
            if (Intrinsics.m151739e(objOpt, JSONObject.NULL)) {
                objOpt = null;
            }
            if (objOpt != null) {
                try {
                    Object objInvoke = function1.invoke(objOpt);
                    if (objInvoke != null) {
                        try {
                            if (valueValidator.mo123489a(objInvoke)) {
                                arrayList.add(objInvoke);
                            } else {
                                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124150f(jSONArrayOptJSONArray, str, i3, objInvoke));
                            }
                        } catch (ClassCastException unused2) {
                            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objInvoke));
                        }
                    }
                } catch (ClassCastException unused3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objOpt));
                } catch (Exception e3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124151g(jSONArrayOptJSONArray, str, i3, objOpt, e3));
                }
            }
        }
        try {
            if (listValidator.isValid(arrayList)) {
                return arrayList;
            }
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, arrayList));
            return null;
        } catch (ClassCastException unused4) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, arrayList));
            return null;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static List m123359Q(JSONObject jSONObject, String str, Function1 function1, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123358P(jSONObject, str, function1, listValidator, m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: R */
    public static List m123360R(JSONObject jSONObject, String str, Function2 function2, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        if (length == 0) {
            List listEmptyList = Collections.emptyList();
            try {
                if (listValidator.isValid(listEmptyList)) {
                    return listEmptyList;
                }
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, listEmptyList));
                return null;
            } catch (ClassCastException unused) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, listEmptyList));
                return null;
            }
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            Object objM123375m = m123375m(jSONArrayOptJSONArray.optJSONObject(i3));
            if (objM123375m != null) {
                try {
                    Object objInvoke = function2.invoke(parsingEnvironment, objM123375m);
                    if (objInvoke != null) {
                        try {
                            if (valueValidator.mo123489a(objInvoke)) {
                                arrayList.add(objInvoke);
                            } else {
                                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124150f(jSONArrayOptJSONArray, str, i3, objInvoke));
                            }
                        } catch (ClassCastException unused2) {
                            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objInvoke));
                        }
                    }
                } catch (ClassCastException unused3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objM123375m));
                } catch (Exception e3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124151g(jSONArrayOptJSONArray, str, i3, objM123375m, e3));
                }
            }
        }
        try {
            if (listValidator.isValid(arrayList)) {
                return arrayList;
            }
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, arrayList));
            return null;
        } catch (ClassCastException unused4) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, arrayList));
            return null;
        }
    }

    /* JADX INFO: renamed from: S */
    public static List m123361S(JSONObject jSONObject, String str, Function2 function2, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123360R(jSONObject, str, function2, listValidator, m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: T */
    public static List m123362T(JSONObject jSONObject, String str, Function2 function2, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123360R(jSONObject, str, function2, m123368f(), m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: e */
    public static ValueValidator m123367e() {
        return f135584a;
    }

    /* JADX INFO: renamed from: f */
    public static ListValidator m123368f() {
        return f135586c;
    }

    /* JADX INFO: renamed from: g */
    static ValueValidator m123369g() {
        return f135585b;
    }

    /* JADX INFO: renamed from: h */
    static Function1 m123370h() {
        return f135587d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ boolean m123371i(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m123372j(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ boolean m123373k(List list) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m123374l(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: m */
    private static Object m123375m(Object obj) {
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: n */
    private static Object m123376n(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || objOpt == JSONObject.NULL) {
            return null;
        }
        return objOpt;
    }

    /* JADX INFO: renamed from: o */
    public static Object m123377o(JSONObject jSONObject, String str, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123378p(jSONObject, str, m123370h(), m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: p */
    public static Object m123378p(JSONObject jSONObject, String str, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        Object objM123376n = m123376n(jSONObject, str);
        if (objM123376n == null) {
            throw ParsingExceptionKt.m124156l(jSONObject, str);
        }
        try {
            Object objInvoke = function1.invoke(objM123376n);
            if (objInvoke == null) {
                throw ParsingExceptionKt.m124152h(jSONObject, str, objM123376n);
            }
            try {
                if (valueValidator.mo123489a(objInvoke)) {
                    return objInvoke;
                }
                throw ParsingExceptionKt.m124152h(jSONObject, str, objInvoke);
            } catch (ClassCastException unused) {
                throw ParsingExceptionKt.m124167w(jSONObject, str, objInvoke);
            }
        } catch (ClassCastException unused2) {
            throw ParsingExceptionKt.m124167w(jSONObject, str, objM123376n);
        } catch (Exception e3) {
            throw ParsingExceptionKt.m124153i(jSONObject, str, objM123376n, e3);
        }
    }

    /* JADX INFO: renamed from: q */
    public static Object m123379q(JSONObject jSONObject, String str, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123378p(jSONObject, str, function1, m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: r */
    public static Object m123380r(JSONObject jSONObject, String str, Function2 function2, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            throw ParsingExceptionKt.m124156l(jSONObject, str);
        }
        try {
            Object objInvoke = function2.invoke(parsingEnvironment, jSONObjectOptJSONObject);
            if (objInvoke == null) {
                throw ParsingExceptionKt.m124152h(jSONObject, str, null);
            }
            try {
                if (valueValidator.mo123489a(objInvoke)) {
                    return objInvoke;
                }
                throw ParsingExceptionKt.m124152h(jSONObject, str, objInvoke);
            } catch (ClassCastException unused) {
                throw ParsingExceptionKt.m124167w(jSONObject, str, objInvoke);
            }
        } catch (ParsingException e3) {
            throw ParsingExceptionKt.m124146b(jSONObject, str, e3);
        }
    }

    /* JADX INFO: renamed from: s */
    public static Object m123381s(JSONObject jSONObject, String str, Function2 function2, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment) {
        return m123380r(jSONObject, str, function2, m123367e(), parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: t */
    public static Expression m123382t(JSONObject jSONObject, String str, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123384v(jSONObject, str, m123370h(), valueValidator, parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: u */
    public static Expression m123383u(JSONObject jSONObject, String str, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123384v(jSONObject, str, m123370h(), m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: v */
    public static Expression m123384v(JSONObject jSONObject, String str, Function1 function1, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        Object objM123376n = m123376n(jSONObject, str);
        if (objM123376n == null) {
            throw ParsingExceptionKt.m124156l(jSONObject, str);
        }
        if (Expression.m124183e(objM123376n)) {
            return new Expression.MutableExpression(str, objM123376n.toString(), function1, valueValidator, parsingErrorLogger, typeHelper, null);
        }
        try {
            Object objInvoke = function1.invoke(objM123376n);
            if (objInvoke == null) {
                throw ParsingExceptionKt.m124152h(jSONObject, str, objM123376n);
            }
            if (!typeHelper.mo123480b(objInvoke)) {
                throw ParsingExceptionKt.m124167w(jSONObject, str, objM123376n);
            }
            try {
                if (valueValidator.mo123489a(objInvoke)) {
                    return Expression.m124182b(objInvoke);
                }
                throw ParsingExceptionKt.m124152h(jSONObject, str, objM123376n);
            } catch (ClassCastException unused) {
                throw ParsingExceptionKt.m124167w(jSONObject, str, objM123376n);
            }
        } catch (ClassCastException unused2) {
            throw ParsingExceptionKt.m124167w(jSONObject, str, objM123376n);
        } catch (Exception e3) {
            throw ParsingExceptionKt.m124153i(jSONObject, str, objM123376n, e3);
        }
    }

    /* JADX INFO: renamed from: w */
    public static Expression m123385w(JSONObject jSONObject, String str, Function1 function1, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123384v(jSONObject, str, function1, m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }

    /* JADX INFO: renamed from: x */
    public static ExpressionList m123386x(JSONObject jSONObject, String str, Function1 function1, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        ExpressionList expressionListM123387y = m123387y(jSONObject, str, function1, listValidator, valueValidator, parsingErrorLogger, parsingEnvironment, typeHelper, ErrorHandler.f135589a);
        if (expressionListM123387y != null) {
            return expressionListM123387y;
        }
        throw ParsingExceptionKt.m124147c(str, jSONObject);
    }

    /* JADX INFO: renamed from: y */
    private static ExpressionList m123387y(JSONObject jSONObject, String str, Function1 function1, ListValidator listValidator, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper, ErrorHandler errorHandler) {
        ErrorHandler errorHandler2;
        int i3;
        ArrayList arrayList;
        int i4;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            errorHandler.mo123389a(ParsingExceptionKt.m124156l(jSONObject, str));
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        if (length == 0) {
            List listEmptyList = Collections.emptyList();
            try {
                if (listValidator.isValid(listEmptyList)) {
                    return f135588e;
                }
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, listEmptyList));
                return f135588e;
            } catch (ClassCastException unused) {
                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124167w(jSONObject, str, listEmptyList));
                return f135588e;
            }
        }
        ArrayList arrayList2 = new ArrayList(length);
        boolean z2 = false;
        int i5 = 0;
        while (i5 < length) {
            Object objM123375m = m123375m(jSONArrayOptJSONArray.opt(i5));
            if (objM123375m == null) {
                i3 = i5;
                arrayList = arrayList2;
                i4 = length;
            } else if (Expression.m124183e(objM123375m)) {
                i3 = i5;
                arrayList = arrayList2;
                i4 = length;
                arrayList.add(new Expression.MutableExpression(str + C14170v8.i.f104246d + i5 + C14170v8.i.f104248e, objM123375m.toString(), function1, valueValidator, parsingErrorLogger, typeHelper, null));
                z2 = true;
            } else {
                i3 = i5;
                arrayList = arrayList2;
                i4 = length;
                try {
                    Object objInvoke = function1.invoke(objM123375m);
                    if (objInvoke != null) {
                        if (typeHelper.mo123480b(objInvoke)) {
                            try {
                                if (valueValidator.mo123489a(objInvoke)) {
                                    arrayList.add(objInvoke);
                                } else {
                                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124150f(jSONArrayOptJSONArray, str, i3, objInvoke));
                                }
                            } catch (ClassCastException unused2) {
                                parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objInvoke));
                            }
                        } else {
                            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objM123375m));
                        }
                    }
                } catch (ClassCastException unused3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124166v(jSONArrayOptJSONArray, str, i3, objM123375m));
                } catch (Exception e3) {
                    parsingErrorLogger.mo123477a(ParsingExceptionKt.m124151g(jSONArrayOptJSONArray, str, i3, objM123375m, e3));
                }
            }
            i5 = i3 + 1;
            arrayList2 = arrayList;
            length = i4;
        }
        ArrayList arrayList3 = arrayList2;
        if (z2) {
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                Object obj = arrayList3.get(i6);
                if (!(obj instanceof Expression)) {
                    arrayList3.set(i6, Expression.m124182b(obj));
                }
            }
            return new MutableExpressionList(str, arrayList3, listValidator, parsingEnvironment.getLogger());
        }
        try {
            if (listValidator.isValid(arrayList3)) {
                return new ConstantExpressionList(arrayList3);
            }
            errorHandler2 = errorHandler;
            try {
                errorHandler2.mo123389a(ParsingExceptionKt.m124152h(jSONObject, str, arrayList3));
                return null;
            } catch (ClassCastException unused4) {
            }
        } catch (ClassCastException unused5) {
            errorHandler2 = errorHandler;
        }
        errorHandler2.mo123389a(ParsingExceptionKt.m124167w(jSONObject, str, arrayList3));
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static ExpressionList m123388z(JSONObject jSONObject, String str, Function1 function1, ListValidator listValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, TypeHelper typeHelper) {
        return m123386x(jSONObject, str, function1, listValidator, m123367e(), parsingErrorLogger, parsingEnvironment, typeHelper);
    }
}
