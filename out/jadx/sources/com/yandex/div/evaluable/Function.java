package com.yandex.div.evaluable;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.evaluable.types.DateTime;
import com.yandex.div.evaluable.types.Url;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000 .2\u00020\u0001:\u0002/0B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u000426\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\f*\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H$ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J4\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\t\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00061"}, m150671d2 = {"Lcom/yandex/div/evaluable/Function;", "", "<init>", "()V", "", "Lcom/yandex/div/evaluable/EvaluableType;", "argTypes", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "type", "declaredType", "", "matches", "Lcom/yandex/div/evaluable/Function$MatchResult;", "j", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)Lcom/yandex/div/evaluable/Function$MatchResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/EvaluableType;Lcom/yandex/div/evaluable/EvaluableType;)Z", "Lcom/yandex/div/evaluable/EvaluationContext;", "evaluationContext", "Lcom/yandex/div/evaluable/ExpressionContext;", "expressionContext", "args", "c", "(Lcom/yandex/div/evaluable/EvaluationContext;Lcom/yandex/div/evaluable/Evaluable;Ljava/util/List;)Ljava/lang/Object;", "h", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;)Lcom/yandex/div/evaluable/Function$MatchResult;", "l", "", "toString", "()Ljava/lang/String;", "f", "Lcom/yandex/div/evaluable/FunctionArgument;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "declaredArgs", "g", "()Lcom/yandex/div/evaluable/EvaluableType;", "resultType", "i", "()Z", "isPure", "e", "hasVarArg", "a", "Companion", "MatchResult", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class Function {

    /* JADX INFO: renamed from: b */
    public static final Function f134451b = new Function() { // from class: com.yandex.div.evaluable.Function$Companion$STUB$1

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String name = "stub";

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List declaredArgs = CollectionsKt.m151042n();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final EvaluableType resultType = EvaluableType.BOOLEAN;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final boolean isPure = true;

        @Override // com.yandex.div.evaluable.Function
        /* JADX INFO: renamed from: c */
        protected Object mo122930c(EvaluationContext evaluationContext, Evaluable expressionContext, List args) {
            Intrinsics.m151744j(evaluationContext, "evaluationContext");
            Intrinsics.m151744j(expressionContext, "expressionContext");
            Intrinsics.m151744j(args, "args");
            return Boolean.TRUE;
        }

        @Override // com.yandex.div.evaluable.Function
        /* JADX INFO: renamed from: d, reason: from getter */
        public List getDeclaredArgs() {
            return this.declaredArgs;
        }

        @Override // com.yandex.div.evaluable.Function
        /* JADX INFO: renamed from: f, reason: from getter */
        public String getName() {
            return this.name;
        }

        @Override // com.yandex.div.evaluable.Function
        /* JADX INFO: renamed from: g, reason: from getter */
        public EvaluableType getResultType() {
            return this.resultType;
        }

        @Override // com.yandex.div.evaluable.Function
        /* JADX INFO: renamed from: i, reason: from getter */
        public boolean getIsPure() {
            return this.isPure;
        }
    };

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/evaluable/Function$MatchResult;", "", "()V", "ArgCountMismatch", "ArgTypeMismatch", "Ok", "Lcom/yandex/div/evaluable/Function$MatchResult$ArgCountMismatch;", "Lcom/yandex/div/evaluable/Function$MatchResult$ArgTypeMismatch;", "Lcom/yandex/div/evaluable/Function$MatchResult$Ok;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class MatchResult {

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/evaluable/Function$MatchResult$ArgCountMismatch;", "Lcom/yandex/div/evaluable/Function$MatchResult;", "", "expected", "<init>", "(I)V", "a", "I", "()I", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class ArgCountMismatch extends MatchResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int expected;

            public ArgCountMismatch(int i3) {
                super(null);
                this.expected = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getExpected() {
                return this.expected;
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/evaluable/Function$MatchResult$ArgTypeMismatch;", "Lcom/yandex/div/evaluable/Function$MatchResult;", "Lcom/yandex/div/evaluable/EvaluableType;", "expected", "actual", "<init>", "(Lcom/yandex/div/evaluable/EvaluableType;Lcom/yandex/div/evaluable/EvaluableType;)V", "a", "Lcom/yandex/div/evaluable/EvaluableType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/evaluable/EvaluableType;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class ArgTypeMismatch extends MatchResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final EvaluableType expected;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final EvaluableType actual;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ArgTypeMismatch(EvaluableType expected, EvaluableType actual) {
                super(null);
                Intrinsics.m151744j(expected, "expected");
                Intrinsics.m151744j(actual, "actual");
                this.expected = expected;
                this.actual = actual;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final EvaluableType getActual() {
                return this.actual;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final EvaluableType getExpected() {
                return this.expected;
            }
        }

        /* JADX INFO: renamed from: com.yandex.div.evaluable.Function$MatchResult$Ok */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/yandex/div/evaluable/Function$MatchResult$Ok;", "Lcom/yandex/div/evaluable/Function$MatchResult;", "()V", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class C19006Ok extends MatchResult {

            /* JADX INFO: renamed from: a */
            public static final C19006Ok f134459a = new C19006Ok();

            private C19006Ok() {
                super(null);
            }
        }

        private MatchResult() {
        }

        public /* synthetic */ MatchResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f134460a;

        static {
            int[] iArr = new int[EvaluableType.values().length];
            try {
                iArr[EvaluableType.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f134460a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final boolean m122928b(EvaluableType evaluableType, EvaluableType evaluableType2) {
        return evaluableType == EvaluableType.INTEGER && WhenMappings.f134460a[evaluableType2.ordinal()] == 1;
    }

    /* JADX INFO: renamed from: j */
    private final MatchResult m122929j(List argTypes, Function2 matches) {
        int size = getDeclaredArgs().size();
        int size2 = m122932e() ? Integer.MAX_VALUE : getDeclaredArgs().size();
        if (argTypes.size() < size || argTypes.size() > size2) {
            return new MatchResult.ArgCountMismatch(size);
        }
        int size3 = argTypes.size();
        for (int i3 = 0; i3 < size3; i3++) {
            EvaluableType type = ((FunctionArgument) getDeclaredArgs().get(RangesKt.m151907h(i3, CollectionsKt.m151044p(getDeclaredArgs())))).getType();
            if (!((Boolean) matches.invoke(argTypes.get(i3), type)).booleanValue()) {
                return new MatchResult.ArgTypeMismatch(type, (EvaluableType) argTypes.get(i3));
            }
        }
        return MatchResult.C19006Ok.f134459a;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Object mo122930c(EvaluationContext evaluationContext, Evaluable expressionContext, List args);

    /* JADX INFO: renamed from: d */
    public abstract List getDeclaredArgs();

    /* JADX INFO: renamed from: e */
    public final boolean m122932e() {
        FunctionArgument functionArgument = (FunctionArgument) CollectionsKt.m151095I0(getDeclaredArgs());
        if (functionArgument != null) {
            return functionArgument.getIsVariadic();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract String getName();

    /* JADX INFO: renamed from: g */
    public abstract EvaluableType getResultType();

    /* JADX INFO: renamed from: h */
    public final Object m122935h(EvaluationContext evaluationContext, Evaluable expressionContext, List args) {
        EvaluableType evaluableType;
        EvaluableType evaluableType2;
        Intrinsics.m151744j(evaluationContext, "evaluationContext");
        Intrinsics.m151744j(expressionContext, "expressionContext");
        Intrinsics.m151744j(args, "args");
        Object objMo122930c = mo122930c(evaluationContext, expressionContext, args);
        EvaluableType.Companion companion = EvaluableType.INSTANCE;
        boolean z2 = objMo122930c instanceof Long;
        if (z2) {
            evaluableType = EvaluableType.INTEGER;
        } else if (objMo122930c instanceof Double) {
            evaluableType = EvaluableType.NUMBER;
        } else if (objMo122930c instanceof Boolean) {
            evaluableType = EvaluableType.BOOLEAN;
        } else if (objMo122930c instanceof String) {
            evaluableType = EvaluableType.STRING;
        } else if (objMo122930c instanceof DateTime) {
            evaluableType = EvaluableType.DATETIME;
        } else if (objMo122930c instanceof Color) {
            evaluableType = EvaluableType.COLOR;
        } else if (objMo122930c instanceof Url) {
            evaluableType = EvaluableType.URL;
        } else if (objMo122930c instanceof JSONObject) {
            evaluableType = EvaluableType.DICT;
        } else {
            if (!(objMo122930c instanceof JSONArray)) {
                if (objMo122930c == null) {
                    throw new EvaluableException("Unable to find type for null", null, 2, null);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to find type for ");
                Intrinsics.m151741g(objMo122930c);
                sb.append(objMo122930c.getClass().getName());
                throw new EvaluableException(sb.toString(), null, 2, null);
            }
            evaluableType = EvaluableType.ARRAY;
        }
        if (evaluableType == getResultType()) {
            return objMo122930c;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Function returned ");
        if (z2) {
            evaluableType2 = EvaluableType.INTEGER;
        } else if (objMo122930c instanceof Double) {
            evaluableType2 = EvaluableType.NUMBER;
        } else if (objMo122930c instanceof Boolean) {
            evaluableType2 = EvaluableType.BOOLEAN;
        } else if (objMo122930c instanceof String) {
            evaluableType2 = EvaluableType.STRING;
        } else if (objMo122930c instanceof DateTime) {
            evaluableType2 = EvaluableType.DATETIME;
        } else if (objMo122930c instanceof Color) {
            evaluableType2 = EvaluableType.COLOR;
        } else if (objMo122930c instanceof Url) {
            evaluableType2 = EvaluableType.URL;
        } else if (objMo122930c instanceof JSONObject) {
            evaluableType2 = EvaluableType.DICT;
        } else {
            if (!(objMo122930c instanceof JSONArray)) {
                if (objMo122930c == null) {
                    throw new EvaluableException("Unable to find type for null", null, 2, null);
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Unable to find type for ");
                Intrinsics.m151741g(objMo122930c);
                sb3.append(objMo122930c.getClass().getName());
                throw new EvaluableException(sb3.toString(), null, 2, null);
            }
            evaluableType2 = EvaluableType.ARRAY;
        }
        sb2.append(evaluableType2);
        sb2.append(", but ");
        sb2.append(getResultType());
        sb2.append(" was expected");
        throw new EvaluableException(sb2.toString(), null, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean getIsPure();

    /* JADX INFO: renamed from: k */
    public final MatchResult m122937k(List argTypes) {
        Intrinsics.m151744j(argTypes, "argTypes");
        return m122929j(argTypes, new Function2<EvaluableType, EvaluableType, Boolean>() { // from class: com.yandex.div.evaluable.Function$matchesArguments$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(EvaluableType type, EvaluableType declaredType) {
                Intrinsics.m151744j(type, "type");
                Intrinsics.m151744j(declaredType, "declaredType");
                return Boolean.valueOf(type == declaredType);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final MatchResult m122938l(List argTypes) {
        Intrinsics.m151744j(argTypes, "argTypes");
        return m122929j(argTypes, new Function2<EvaluableType, EvaluableType, Boolean>() { // from class: com.yandex.div.evaluable.Function$matchesArgumentsWithCast$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(EvaluableType type, EvaluableType declaredType) {
                Intrinsics.m151744j(type, "type");
                Intrinsics.m151744j(declaredType, "declaredType");
                return Boolean.valueOf(type == declaredType || this.f134462g.m122928b(type, declaredType));
            }
        });
    }

    public String toString() {
        return CollectionsKt.m151091E0(getDeclaredArgs(), null, getName() + '(', ")", 0, null, new Function1<FunctionArgument, CharSequence>() { // from class: com.yandex.div.evaluable.Function.toString.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(FunctionArgument arg) {
                Intrinsics.m151744j(arg, "arg");
                if (!arg.getIsVariadic()) {
                    return arg.getType().toString();
                }
                return "vararg " + arg.getType();
            }
        }, 25, null);
    }
}
