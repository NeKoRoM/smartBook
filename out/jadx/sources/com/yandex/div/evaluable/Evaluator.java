package com.yandex.div.evaluable;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.evaluable.internal.Token;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.evaluable.types.DateTime;
import com.yandex.div.evaluable.types.Url;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0001PB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0012¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0012¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0012¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0016\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0015*\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0000H\u0012¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00182\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001dH\u0012¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\"\u001a\u00020!H\u0012¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00012\u0006\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00012\u0006\u0010.\u001a\u00020-H\u0010¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00012\u0006\u00102\u001a\u000201H\u0010¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00012\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00012\u0006\u0010:\u001a\u000209H\u0010¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u00012\u0006\u0010>\u001a\u00020=H\u0010¢\u0006\u0004\b?\u0010@J\u0017\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0010¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00012\u0006\u0010G\u001a\u00020FH\u0010¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00012\u0006\u0010G\u001a\u00020JH\u0010¢\u0006\u0004\bK\u0010LR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010M\u001a\u0004\bN\u0010O¨\u0006Q"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluator;", "", "Lcom/yandex/div/evaluable/EvaluationContext;", "evaluationContext", "<init>", "(Lcom/yandex/div/evaluable/EvaluationContext;)V", "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Logical;", "operator", TtmlNode.LEFT, "Lkotlin/Function0;", "rightEvaluator", "j", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Logical;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Equality;", TtmlNode.RIGHT, "h", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Equality;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Comparison;", "g", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Comparison;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "f", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Comparison;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Object;", "Lkotlin/Pair;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;", "Lcom/yandex/div/evaluable/Function;", "function", "", "args", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/Function;Ljava/util/List;)Ljava/util/List;", "Lcom/yandex/div/evaluable/EvaluableType;", "type", "c", "(Ljava/lang/Object;Lcom/yandex/div/evaluable/EvaluableType;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable;", "expr", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluable;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$Unary;", "unary", "o", "(Lcom/yandex/div/evaluable/Evaluable$Unary;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$Binary;", BuildConfig.SDK_DEPENDENCY, "e", "(Lcom/yandex/div/evaluable/Evaluable$Binary;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$Ternary;", "ternary", "m", "(Lcom/yandex/div/evaluable/Evaluable$Ternary;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$Try;", "tryEvaluable", C13832nb.f102296q, "(Lcom/yandex/div/evaluable/Evaluable$Try;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$MethodCall;", "methodCall", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/evaluable/Evaluable$MethodCall;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$FunctionCall;", "functionCall", "i", "(Lcom/yandex/div/evaluable/Evaluable$FunctionCall;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$StringTemplate;", "stringTemplate", "", "l", "(Lcom/yandex/div/evaluable/Evaluable$StringTemplate;)Ljava/lang/String;", "Lcom/yandex/div/evaluable/Evaluable$Value;", NotificationCompat.CATEGORY_CALL, TtmlNode.TAG_P, "(Lcom/yandex/div/evaluable/Evaluable$Value;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/Evaluable$Variable;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div/evaluable/Evaluable$Variable;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/EvaluationContext;", "r", "()Lcom/yandex/div/evaluable/EvaluationContext;", "Companion", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class Evaluator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final EvaluationContext evaluationContext;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluator$Companion;", "", "<init>", "()V", "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Sum;", "operator", TtmlNode.LEFT, TtmlNode.RIGHT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Sum;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Factor;", "a", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary$Factor;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.m151739e(r13, -1L) != false) goto L21;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object m122920a(Token.Operator.Binary.Factor operator, Object left, Object right) {
            double dDoubleValue;
            long jLongValue;
            Intrinsics.m151744j(operator, "operator");
            Intrinsics.m151744j(left, "left");
            Intrinsics.m151744j(right, "right");
            if (!(left instanceof Long) || !(right instanceof Long)) {
                if (!(left instanceof Double) || !(right instanceof Double)) {
                    EvaluableExceptionKt.m122886c(operator, left, right);
                    throw new KotlinNothingValueException();
                }
                if (operator instanceof Token.Operator.Binary.Factor.Multiplication) {
                    dDoubleValue = ((Number) left).doubleValue() * ((Number) right).doubleValue();
                } else if (operator instanceof Token.Operator.Binary.Factor.Division) {
                    Number number = (Number) right;
                    if (number.doubleValue() == 0.0d) {
                        EvaluableExceptionKt.m122888e(left + " / " + right, "Division by zero is not supported.", null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                    dDoubleValue = ((Number) left).doubleValue() / number.doubleValue();
                } else {
                    if (!(operator instanceof Token.Operator.Binary.Factor.Modulo)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Number number2 = (Number) right;
                    if (number2.doubleValue() == 0.0d) {
                        EvaluableExceptionKt.m122888e(left + " % " + right, "Division by zero is not supported.", null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                    dDoubleValue = ((Number) left).doubleValue() % number2.doubleValue();
                }
                return Double.valueOf(dDoubleValue);
            }
            if (operator instanceof Token.Operator.Binary.Factor.Multiplication) {
                Number number3 = (Number) left;
                Number number4 = (Number) right;
                long jLongValue2 = number3.longValue() * number4.longValue();
                if (((Math.abs(number3.longValue()) | Math.abs(number4.longValue())) >>> 31) != 0) {
                    if (!Intrinsics.m151739e(right, 0L)) {
                        long jLongValue3 = jLongValue2 / number4.longValue();
                        if ((left instanceof Long) && jLongValue3 == number3.longValue()) {
                        }
                        throw new IntegerOverflow(left + " * " + right, null, 2, null);
                    }
                    if (Intrinsics.m151739e(left, Long.MIN_VALUE)) {
                    }
                }
                return Long.valueOf(jLongValue2);
            }
            if (operator instanceof Token.Operator.Binary.Factor.Division) {
                if (Intrinsics.m151739e(right, 0L)) {
                    EvaluableExceptionKt.m122888e(left + " / " + right, "Division by zero is not supported.", null, 4, null);
                    throw new KotlinNothingValueException();
                }
                jLongValue = ((Number) left).longValue() / ((Number) right).longValue();
            } else {
                if (!(operator instanceof Token.Operator.Binary.Factor.Modulo)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (Intrinsics.m151739e(right, 0L)) {
                    EvaluableExceptionKt.m122888e(left + " % " + right, "Division by zero is not supported.", null, 4, null);
                    throw new KotlinNothingValueException();
                }
                jLongValue = ((Number) left).longValue() % ((Number) right).longValue();
            }
            return Long.valueOf(jLongValue);
        }

        /* JADX INFO: renamed from: b */
        public final Object m122921b(Token.Operator.Binary.Sum operator, Object left, Object right) {
            double dDoubleValue;
            Intrinsics.m151744j(operator, "operator");
            Intrinsics.m151744j(left, "left");
            Intrinsics.m151744j(right, "right");
            if ((left instanceof String) && (right instanceof String)) {
                if (!(operator instanceof Token.Operator.Binary.Sum.Plus)) {
                    EvaluableExceptionKt.m122886c(operator, left, right);
                    throw new KotlinNothingValueException();
                }
                StringBuilder sb = new StringBuilder();
                sb.append(left);
                sb.append(right);
                return sb.toString();
            }
            if (!(left instanceof Long) || !(right instanceof Long)) {
                if (!(left instanceof Double) || !(right instanceof Double)) {
                    EvaluableExceptionKt.m122886c(operator, left, right);
                    throw new KotlinNothingValueException();
                }
                if (operator instanceof Token.Operator.Binary.Sum.Plus) {
                    dDoubleValue = ((Number) left).doubleValue() + ((Number) right).doubleValue();
                } else {
                    if (!(operator instanceof Token.Operator.Binary.Sum.Minus)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    dDoubleValue = ((Number) left).doubleValue() - ((Number) right).doubleValue();
                }
                return Double.valueOf(dDoubleValue);
            }
            if (operator instanceof Token.Operator.Binary.Sum.Plus) {
                Number number = (Number) left;
                Number number2 = (Number) right;
                long jLongValue = number.longValue() + number2.longValue();
                if (((number.longValue() ^ jLongValue) & (number2.longValue() ^ jLongValue)) >= 0) {
                    return Long.valueOf(jLongValue);
                }
                throw new IntegerOverflow(left + " + " + right, null, 2, null);
            }
            if (!(operator instanceof Token.Operator.Binary.Sum.Minus)) {
                throw new NoWhenBranchMatchedException();
            }
            Number number3 = (Number) left;
            Number number4 = (Number) right;
            long jLongValue2 = number3.longValue() - number4.longValue();
            if (((number3.longValue() ^ number4.longValue()) & (number3.longValue() ^ jLongValue2)) >= 0) {
                return Long.valueOf(jLongValue2);
            }
            throw new IntegerOverflow(left + " - " + right, null, 2, null);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f134446a;

        static {
            int[] iArr = new int[EvaluableType.values().length];
            try {
                iArr[EvaluableType.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f134446a = iArr;
        }
    }

    public Evaluator(EvaluationContext evaluationContext) {
        Intrinsics.m151744j(evaluationContext, "evaluationContext");
        this.evaluationContext = evaluationContext;
    }

    /* JADX INFO: renamed from: a */
    private Pair m122902a(Object left, Object right) {
        if (Intrinsics.m151739e(left.getClass(), right.getClass())) {
            return TuplesKt.m150704a(left, right);
        }
        if ((left instanceof Long) && (right instanceof Double)) {
            return TuplesKt.m150704a(Double.valueOf(((Number) left).longValue()), right);
        }
        return ((left instanceof Double) && (right instanceof Long)) ? TuplesKt.m150704a(left, Double.valueOf(((Number) right).longValue())) : TuplesKt.m150704a(left, right);
    }

    /* JADX INFO: renamed from: b */
    private List m122903b(Function function, List args) {
        EvaluableType evaluableType;
        List listMo122931d = function.getDeclaredArgs();
        List list = args;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        int i3 = 0;
        for (Object objM122904c : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            EvaluableType type = ((FunctionArgument) listMo122931d.get(RangesKt.m151907h(i3, CollectionsKt.m151044p(listMo122931d)))).getType();
            EvaluableType.Companion companion = EvaluableType.INSTANCE;
            if (objM122904c instanceof Long) {
                evaluableType = EvaluableType.INTEGER;
            } else if (objM122904c instanceof Double) {
                evaluableType = EvaluableType.NUMBER;
            } else if (objM122904c instanceof Boolean) {
                evaluableType = EvaluableType.BOOLEAN;
            } else if (objM122904c instanceof String) {
                evaluableType = EvaluableType.STRING;
            } else if (objM122904c instanceof DateTime) {
                evaluableType = EvaluableType.DATETIME;
            } else if (objM122904c instanceof Color) {
                evaluableType = EvaluableType.COLOR;
            } else if (objM122904c instanceof Url) {
                evaluableType = EvaluableType.URL;
            } else if (objM122904c instanceof JSONObject) {
                evaluableType = EvaluableType.DICT;
            } else {
                if (!(objM122904c instanceof JSONArray)) {
                    if (objM122904c == null) {
                        throw new EvaluableException("Unable to find type for null", null, 2, null);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unable to find type for ");
                    Intrinsics.m151741g(objM122904c);
                    sb.append(objM122904c.getClass().getName());
                    throw new EvaluableException(sb.toString(), null, 2, null);
                }
                evaluableType = EvaluableType.ARRAY;
            }
            if (type != evaluableType) {
                objM122904c = m122904c(objM122904c, type);
            }
            arrayList.add(objM122904c);
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private Object m122904c(Object obj, EvaluableType evaluableType) {
        return ((obj instanceof Long) && WhenMappings.f134446a[evaluableType.ordinal()] == 1) ? Double.valueOf(((Number) obj).longValue()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    /* JADX INFO: renamed from: f */
    private Object m122905f(Token.Operator.Binary.Comparison operator, Comparable left, Comparable right) {
        boolean z2 = false;
        if (operator instanceof Token.Operator.Binary.Comparison.Less) {
            if (left.compareTo(right) < 0) {
                z2 = true;
            }
        } else if (operator instanceof Token.Operator.Binary.Comparison.LessOrEqual) {
            if (left.compareTo(right) <= 0) {
                z2 = true;
            }
        } else if (operator instanceof Token.Operator.Binary.Comparison.GreaterOrEqual) {
            if (left.compareTo(right) >= 0) {
                z2 = true;
            }
        } else {
            if (!(operator instanceof Token.Operator.Binary.Comparison.Greater)) {
                throw new NoWhenBranchMatchedException();
            }
            if (left.compareTo(right) > 0) {
                z2 = true;
            }
        }
        return Boolean.valueOf(z2);
    }

    /* JADX INFO: renamed from: g */
    private Object m122906g(Token.Operator.Binary.Comparison operator, Object left, Object right) {
        if ((left instanceof Double) && (right instanceof Double)) {
            return m122905f(operator, (Comparable) left, (Comparable) right);
        }
        if ((left instanceof Long) && (right instanceof Long)) {
            return m122905f(operator, (Comparable) left, (Comparable) right);
        }
        if ((left instanceof DateTime) && (right instanceof DateTime)) {
            return m122905f(operator, (Comparable) left, (Comparable) right);
        }
        EvaluableExceptionKt.m122886c(operator, left, right);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: h */
    private Object m122907h(Token.Operator.Binary.Equality operator, Object left, Object right) {
        boolean zM151739e;
        if (operator instanceof Token.Operator.Binary.Equality.Equal) {
            zM151739e = Intrinsics.m151739e(left, right);
        } else {
            if (!(operator instanceof Token.Operator.Binary.Equality.NotEqual)) {
                throw new NoWhenBranchMatchedException();
            }
            zM151739e = !Intrinsics.m151739e(left, right);
        }
        return Boolean.valueOf(zM151739e);
    }

    /* JADX INFO: renamed from: j */
    private Object m122908j(Token.Operator.Binary.Logical operator, Object left, Function0 rightEvaluator) {
        if (!(left instanceof Boolean)) {
            EvaluableExceptionKt.m122888e(left + ' ' + operator + " ...", '\'' + operator + "' must be called with boolean operands.", null, 4, null);
            throw new KotlinNothingValueException();
        }
        boolean z2 = operator instanceof Token.Operator.Binary.Logical.C19016Or;
        if (z2 && ((Boolean) left).booleanValue()) {
            return left;
        }
        if ((operator instanceof Token.Operator.Binary.Logical.And) && !((Boolean) left).booleanValue()) {
            return left;
        }
        Object objInvoke = rightEvaluator.invoke();
        if (!(objInvoke instanceof Boolean)) {
            EvaluableExceptionKt.m122886c(operator, left, objInvoke);
            throw new KotlinNothingValueException();
        }
        boolean z3 = true;
        if (!z2 ? !((Boolean) left).booleanValue() || !((Boolean) objInvoke).booleanValue() : !((Boolean) left).booleanValue() && !((Boolean) objInvoke).booleanValue()) {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }

    /* JADX INFO: renamed from: d */
    public Object m122909d(Evaluable expr) {
        Intrinsics.m151744j(expr, "expr");
        try {
            return expr.m122860c(this);
        } catch (EvaluableException e3) {
            throw e3;
        } catch (Exception e4) {
            String message = e4.getMessage();
            if (message == null) {
                message = "";
            }
            throw new EvaluableException(message, e4);
        }
    }

    /* JADX INFO: renamed from: e */
    public Object m122910e(final Evaluable.Binary binary) {
        Intrinsics.m151744j(binary, "binary");
        Object objM122909d = m122909d(binary.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String());
        binary.m122864g(binary.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String().getIsCacheable());
        if (binary.getToken() instanceof Token.Operator.Binary.Logical) {
            return m122908j((Token.Operator.Binary.Logical) binary.getToken(), objM122909d, new Function0<Object>() { // from class: com.yandex.div.evaluable.Evaluator$evalBinary$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Object objM122909d2 = this.f134447g.m122909d(binary.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String());
                    Evaluable.Binary binary2 = binary;
                    binary2.m122864g(binary2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String().getIsCacheable());
                    return objM122909d2;
                }
            });
        }
        Object objM122909d2 = m122909d(binary.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String());
        binary.m122864g(binary.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String().getIsCacheable());
        Pair pairM122902a = m122902a(objM122909d, objM122909d2);
        Object first = pairM122902a.getFirst();
        Object second = pairM122902a.getSecond();
        if (!Intrinsics.m151739e(first.getClass(), second.getClass())) {
            EvaluableExceptionKt.m122886c(binary.getToken(), first, second);
            throw new KotlinNothingValueException();
        }
        Token.Operator.Binary token = binary.getToken();
        if (token instanceof Token.Operator.Binary.Equality) {
            return m122907h((Token.Operator.Binary.Equality) binary.getToken(), first, second);
        }
        if (token instanceof Token.Operator.Binary.Sum) {
            return INSTANCE.m122921b((Token.Operator.Binary.Sum) binary.getToken(), first, second);
        }
        if (token instanceof Token.Operator.Binary.Factor) {
            return INSTANCE.m122920a((Token.Operator.Binary.Factor) binary.getToken(), first, second);
        }
        if (token instanceof Token.Operator.Binary.Comparison) {
            return m122906g((Token.Operator.Binary.Comparison) binary.getToken(), first, second);
        }
        EvaluableExceptionKt.m122886c(binary.getToken(), first, second);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: i */
    public Object m122911i(Evaluable.FunctionCall functionCall) {
        EvaluableType evaluableType;
        Intrinsics.m151744j(functionCall, "functionCall");
        ArrayList arrayList = new ArrayList();
        for (Evaluable evaluable : functionCall.getArguments()) {
            arrayList.add(m122909d(evaluable));
            functionCall.m122864g(evaluable.getIsCacheable());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (Object obj : arrayList) {
            EvaluableType.Companion companion = EvaluableType.INSTANCE;
            if (obj instanceof Long) {
                evaluableType = EvaluableType.INTEGER;
            } else if (obj instanceof Double) {
                evaluableType = EvaluableType.NUMBER;
            } else if (obj instanceof Boolean) {
                evaluableType = EvaluableType.BOOLEAN;
            } else if (obj instanceof String) {
                evaluableType = EvaluableType.STRING;
            } else if (obj instanceof DateTime) {
                evaluableType = EvaluableType.DATETIME;
            } else if (obj instanceof Color) {
                evaluableType = EvaluableType.COLOR;
            } else if (obj instanceof Url) {
                evaluableType = EvaluableType.URL;
            } else if (obj instanceof JSONObject) {
                evaluableType = EvaluableType.DICT;
            } else {
                if (!(obj instanceof JSONArray)) {
                    if (obj == null) {
                        throw new EvaluableException("Unable to find type for null", null, 2, null);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unable to find type for ");
                    Intrinsics.m151741g(obj);
                    sb.append(obj.getClass().getName());
                    throw new EvaluableException(sb.toString(), null, 2, null);
                }
                evaluableType = EvaluableType.ARRAY;
            }
            arrayList2.add(evaluableType);
        }
        try {
            Function functionMo122948b = getEvaluationContext().getFunctionProvider().mo122948b(functionCall.getToken().getName(), arrayList2);
            Evaluable evaluableM122922a = ExpressionContext.m122922a(functionCall);
            functionCall.m122864g(functionMo122948b.getIsPure());
            try {
                return functionMo122948b.m122935h(getEvaluationContext(), evaluableM122922a, m122903b(functionMo122948b, arrayList));
            } catch (IntegerOverflow unused) {
                throw new IntegerOverflow(EvaluableExceptionKt.m122884a(functionMo122948b.getName(), arrayList), null, 2, null);
            }
        } catch (EvaluableException e3) {
            String name = functionCall.getToken().getName();
            String message = e3.getMessage();
            if (message == null) {
                message = "";
            }
            EvaluableExceptionKt.m122890g(name, arrayList, message, null, 8, null);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: k */
    public Object m122912k(Evaluable.MethodCall methodCall) {
        EvaluableType evaluableType;
        Intrinsics.m151744j(methodCall, "methodCall");
        ArrayList arrayList = new ArrayList();
        for (Evaluable evaluable : methodCall.getArguments()) {
            arrayList.add(m122909d(evaluable));
            methodCall.m122864g(evaluable.getIsCacheable());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (Object obj : arrayList) {
            EvaluableType.Companion companion = EvaluableType.INSTANCE;
            if (obj instanceof Long) {
                evaluableType = EvaluableType.INTEGER;
            } else if (obj instanceof Double) {
                evaluableType = EvaluableType.NUMBER;
            } else if (obj instanceof Boolean) {
                evaluableType = EvaluableType.BOOLEAN;
            } else if (obj instanceof String) {
                evaluableType = EvaluableType.STRING;
            } else if (obj instanceof DateTime) {
                evaluableType = EvaluableType.DATETIME;
            } else if (obj instanceof Color) {
                evaluableType = EvaluableType.COLOR;
            } else if (obj instanceof Url) {
                evaluableType = EvaluableType.URL;
            } else if (obj instanceof JSONObject) {
                evaluableType = EvaluableType.DICT;
            } else {
                if (!(obj instanceof JSONArray)) {
                    if (obj == null) {
                        throw new EvaluableException("Unable to find type for null", null, 2, null);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unable to find type for ");
                    Intrinsics.m151741g(obj);
                    sb.append(obj.getClass().getName());
                    throw new EvaluableException(sb.toString(), null, 2, null);
                }
                evaluableType = EvaluableType.ARRAY;
            }
            arrayList2.add(evaluableType);
        }
        try {
            Function functionMo122947a = getEvaluationContext().getFunctionProvider().mo122947a(methodCall.getToken().getName(), arrayList2);
            Evaluable evaluableM122922a = ExpressionContext.m122922a(methodCall);
            methodCall.m122864g(functionMo122947a.getIsPure());
            return functionMo122947a.m122935h(getEvaluationContext(), evaluableM122922a, m122903b(functionMo122947a, arrayList));
        } catch (EvaluableException e3) {
            String name = methodCall.getToken().getName();
            String message = e3.getMessage();
            if (message == null) {
                message = "";
            }
            EvaluableExceptionKt.m122891h(name, arrayList, message, e3);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: l */
    public String m122913l(Evaluable.StringTemplate stringTemplate) {
        Intrinsics.m151744j(stringTemplate, "stringTemplate");
        ArrayList arrayList = new ArrayList();
        for (Evaluable evaluable : stringTemplate.getArguments()) {
            arrayList.add(m122909d(evaluable).toString());
            stringTemplate.m122864g(evaluable.getIsCacheable());
        }
        return CollectionsKt.m151091E0(arrayList, "", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: m */
    public Object m122914m(Evaluable.Ternary ternary) {
        Intrinsics.m151744j(ternary, "ternary");
        if (!(ternary.getToken() instanceof Token.Operator.TernaryIfElse)) {
            EvaluableExceptionKt.m122888e(ternary.getRawExpr(), ternary.getToken() + " was incorrectly parsed as a ternary operator.", null, 4, null);
            throw new KotlinNothingValueException();
        }
        Object objM122909d = m122909d(ternary.getFirstExpression());
        ternary.m122864g(ternary.getFirstExpression().getIsCacheable());
        if (objM122909d instanceof Boolean) {
            if (((Boolean) objM122909d).booleanValue()) {
                Object objM122909d2 = m122909d(ternary.getSecondExpression());
                ternary.m122864g(ternary.getSecondExpression().getIsCacheable());
                return objM122909d2;
            }
            Object objM122909d3 = m122909d(ternary.getThirdExpression());
            ternary.m122864g(ternary.getThirdExpression().getIsCacheable());
            return objM122909d3;
        }
        EvaluableExceptionKt.m122888e(ternary.getFirstExpression() + " ? " + ternary.getSecondExpression() + " : " + ternary.getThirdExpression(), "Ternary must be called with a Boolean value as a condition.", null, 4, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: n */
    public Object m122915n(Evaluable.Try tryEvaluable) {
        Object objM150685b;
        Intrinsics.m151744j(tryEvaluable, "tryEvaluable");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objM122909d = m122909d(tryEvaluable.getTryExpression());
            tryEvaluable.m122864g(tryEvaluable.getTryExpression().getIsCacheable());
            objM150685b = Result.m150685b(objM122909d);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150688e(objM150685b) == null) {
            return objM150685b;
        }
        Object objM122909d2 = m122909d(tryEvaluable.getFallbackExpression());
        tryEvaluable.m122864g(tryEvaluable.getFallbackExpression().getIsCacheable());
        return objM122909d2;
    }

    /* JADX INFO: renamed from: o */
    public Object m122916o(Evaluable.Unary unary) {
        Intrinsics.m151744j(unary, "unary");
        Object objM122909d = m122909d(unary.getExpression());
        unary.m122864g(unary.getExpression().getIsCacheable());
        Token.Operator token = unary.getToken();
        if (token instanceof Token.Operator.Unary.Plus) {
            if (objM122909d instanceof Long) {
                return Long.valueOf(((Number) objM122909d).longValue());
            }
            if (objM122909d instanceof Double) {
                return Double.valueOf(((Number) objM122909d).doubleValue());
            }
            StringBuilder sb = new StringBuilder();
            sb.append('+');
            sb.append(objM122909d);
            EvaluableExceptionKt.m122888e(sb.toString(), "A Number is expected after a unary plus.", null, 4, null);
            throw new KotlinNothingValueException();
        }
        if (token instanceof Token.Operator.Unary.Minus) {
            if (objM122909d instanceof Long) {
                return Long.valueOf(-((Number) objM122909d).longValue());
            }
            if (objM122909d instanceof Double) {
                return Double.valueOf(-((Number) objM122909d).doubleValue());
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('-');
            sb2.append(objM122909d);
            EvaluableExceptionKt.m122888e(sb2.toString(), "A Number is expected after a unary minus.", null, 4, null);
            throw new KotlinNothingValueException();
        }
        if (!Intrinsics.m151739e(token, Token.Operator.Unary.Not.f135368a)) {
            throw new EvaluableException(unary.getToken() + " was incorrectly parsed as a unary operator.", null, 2, null);
        }
        if (objM122909d instanceof Boolean) {
            return Boolean.valueOf(!((Boolean) objM122909d).booleanValue());
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append('!');
        sb3.append(objM122909d);
        EvaluableExceptionKt.m122888e(sb3.toString(), "A Boolean is expected after a unary not.", null, 4, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: p */
    public Object m122917p(Evaluable.Value call) {
        Intrinsics.m151744j(call, "call");
        Token.Operand.Literal token = call.getToken();
        if (token instanceof Token.Operand.Literal.Num) {
            return ((Token.Operand.Literal.Num) token).getValue();
        }
        if (token instanceof Token.Operand.Literal.Bool) {
            return Boolean.valueOf(((Token.Operand.Literal.Bool) token).getValue());
        }
        if (token instanceof Token.Operand.Literal.Str) {
            return ((Token.Operand.Literal.Str) token).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: q */
    public Object m122918q(Evaluable.Variable call) {
        Intrinsics.m151744j(call, "call");
        Object obj = getEvaluationContext().getVariableProvider().get(call.getToken());
        if (obj != null) {
            return obj;
        }
        throw new MissingVariableException(call.getToken(), null, 2, null);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public EvaluationContext getEvaluationContext() {
        return this.evaluationContext;
    }
}
