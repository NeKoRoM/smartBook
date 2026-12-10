package com.yandex.div.evaluable;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.evaluable.internal.Token;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.evaluable.types.DateTime;
import com.yandex.div.evaluable.types.Url;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0002\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0002\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a%\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u0019\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0000*\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"", "expression", "reason", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/Void;", "name", "", "", "args", "f", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/Void;", "h", "a", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary;", "operator", TtmlNode.LEFT, TtmlNode.RIGHT, "c", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Void;", "j", "(Ljava/util/List;)Ljava/lang/String;", "i", "(Ljava/lang/Object;)Ljava/lang/String;", "div-evaluable"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class EvaluableExceptionKt {
    /* JADX INFO: renamed from: a */
    public static final String m122884a(String name, List args) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        return CollectionsKt.m151091E0(args, null, name + '(', ")", 0, null, new Function1<Object, CharSequence>() { // from class: com.yandex.div.evaluable.EvaluableExceptionKt$functionToMessageFormat$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return EvaluableExceptionKt.m122892i(it);
            }
        }, 25, null);
    }

    /* JADX INFO: renamed from: b */
    public static final String m122885b(String name, List args) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        if (args.size() <= 1) {
            return name + "()";
        }
        return CollectionsKt.m151091E0(args.subList(1, args.size()), StringUtils.COMMA, CollectionsKt.m151148u0(args) + '.' + name + '(', ")", 0, null, null, 56, null);
    }

    /* JADX INFO: renamed from: c */
    public static final Void m122886c(Token.Operator.Binary operator, Object left, Object right) {
        EvaluableType evaluableType;
        String string;
        EvaluableType evaluableType2;
        EvaluableType evaluableType3;
        Intrinsics.m151744j(operator, "operator");
        Intrinsics.m151744j(left, "left");
        Intrinsics.m151744j(right, "right");
        String str = m122892i(left) + ' ' + operator + ' ' + m122892i(right);
        if (Intrinsics.m151739e(left.getClass(), right.getClass())) {
            StringBuilder sb = new StringBuilder();
            EvaluableType.Companion companion = EvaluableType.INSTANCE;
            if (left instanceof Long) {
                evaluableType = EvaluableType.INTEGER;
            } else if (left instanceof Double) {
                evaluableType = EvaluableType.NUMBER;
            } else if (left instanceof Boolean) {
                evaluableType = EvaluableType.BOOLEAN;
            } else if (left instanceof String) {
                evaluableType = EvaluableType.STRING;
            } else if (left instanceof DateTime) {
                evaluableType = EvaluableType.DATETIME;
            } else if (left instanceof Color) {
                evaluableType = EvaluableType.COLOR;
            } else if (left instanceof Url) {
                evaluableType = EvaluableType.URL;
            } else if (left instanceof JSONObject) {
                evaluableType = EvaluableType.DICT;
            } else {
                if (!(left instanceof JSONArray)) {
                    throw new EvaluableException("Unable to find type for " + left.getClass().getName(), null, 2, null);
                }
                evaluableType = EvaluableType.ARRAY;
            }
            sb.append(evaluableType.getTypeName());
            sb.append(" type");
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("different types: ");
            EvaluableType.Companion companion2 = EvaluableType.INSTANCE;
            if (left instanceof Long) {
                evaluableType2 = EvaluableType.INTEGER;
            } else if (left instanceof Double) {
                evaluableType2 = EvaluableType.NUMBER;
            } else if (left instanceof Boolean) {
                evaluableType2 = EvaluableType.BOOLEAN;
            } else if (left instanceof String) {
                evaluableType2 = EvaluableType.STRING;
            } else if (left instanceof DateTime) {
                evaluableType2 = EvaluableType.DATETIME;
            } else if (left instanceof Color) {
                evaluableType2 = EvaluableType.COLOR;
            } else if (left instanceof Url) {
                evaluableType2 = EvaluableType.URL;
            } else if (left instanceof JSONObject) {
                evaluableType2 = EvaluableType.DICT;
            } else {
                if (!(left instanceof JSONArray)) {
                    throw new EvaluableException("Unable to find type for " + left.getClass().getName(), null, 2, null);
                }
                evaluableType2 = EvaluableType.ARRAY;
            }
            sb2.append(evaluableType2.getTypeName());
            sb2.append(" and ");
            if (right instanceof Long) {
                evaluableType3 = EvaluableType.INTEGER;
            } else if (right instanceof Double) {
                evaluableType3 = EvaluableType.NUMBER;
            } else if (right instanceof Boolean) {
                evaluableType3 = EvaluableType.BOOLEAN;
            } else if (right instanceof String) {
                evaluableType3 = EvaluableType.STRING;
            } else if (right instanceof DateTime) {
                evaluableType3 = EvaluableType.DATETIME;
            } else if (right instanceof Color) {
                evaluableType3 = EvaluableType.COLOR;
            } else if (right instanceof Url) {
                evaluableType3 = EvaluableType.URL;
            } else if (right instanceof JSONObject) {
                evaluableType3 = EvaluableType.DICT;
            } else {
                if (!(right instanceof JSONArray)) {
                    throw new EvaluableException("Unable to find type for " + right.getClass().getName(), null, 2, null);
                }
                evaluableType3 = EvaluableType.ARRAY;
            }
            sb2.append(evaluableType3.getTypeName());
            string = sb2.toString();
        }
        m122888e(str, "Operator '" + operator + "' cannot be applied to " + string + '.', null, 4, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: d */
    public static final Void m122887d(String expression, String reason, Exception exc) {
        Intrinsics.m151744j(expression, "expression");
        Intrinsics.m151744j(reason, "reason");
        throw new EvaluableException("Failed to evaluate [" + expression + "]. " + reason, exc);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Void m122888e(String str, String str2, Exception exc, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            exc = null;
        }
        return m122887d(str, str2, exc);
    }

    /* JADX INFO: renamed from: f */
    public static final Void m122889f(String name, List args, String reason, Exception exc) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        Intrinsics.m151744j(reason, "reason");
        m122887d(m122884a(name, args), reason, exc);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Void m122890g(String str, List list, String str2, Exception exc, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            exc = null;
        }
        return m122889f(str, list, str2, exc);
    }

    /* JADX INFO: renamed from: h */
    public static final Void m122891h(String name, List args, String reason, Exception exc) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        Intrinsics.m151744j(reason, "reason");
        m122887d(m122885b(name, args), reason, exc);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: i */
    public static final String m122892i(Object obj) {
        Intrinsics.m151744j(obj, "<this>");
        if (obj instanceof JSONArray) {
            return "<array>";
        }
        if (obj instanceof JSONObject) {
            return "<dict>";
        }
        if (!(obj instanceof String)) {
            return obj.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append('\'');
        sb.append(obj);
        sb.append('\'');
        return sb.toString();
    }

    /* JADX INFO: renamed from: j */
    public static final String m122893j(List list) {
        Intrinsics.m151744j(list, "<this>");
        return CollectionsKt.m151091E0(list, ", ", null, null, 0, null, new Function1<Object, CharSequence>() { // from class: com.yandex.div.evaluable.EvaluableExceptionKt$toMessageFormat$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return EvaluableExceptionKt.m122892i(it);
            }
        }, 30, null);
    }
}
