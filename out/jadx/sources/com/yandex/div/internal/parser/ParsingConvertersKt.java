package com.yandex.div.internal.parser;

import android.net.Uri;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.internal.util.ConvertUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\"3\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\";\u0010\u000b\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000j\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\n\u0010\u0007\"3\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\u000e\u0010\u0007\"3\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u0000j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f`\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0005\u001a\u0004\b\u0011\u0010\u0007\"7\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0000j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0013`\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u0004\u0010\u0007\"3\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0000j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016`\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0005\u001a\u0004\b\r\u0010\u0007\"3\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0000j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018`\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0005\u001a\u0004\b\u0010\u0010\u0007*.\u0010\u001c\u001a\u0004\b\u0000\u0010\u001a\u001a\u0004\b\u0001\u0010\u001b\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000¨\u0006\u001d"}, m150671d2 = {"Lkotlin/Function1;", "", "", "Lcom/yandex/div/internal/parser/Converter;", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function1;", "COLOR_INT_TO_STRING", "", "e", "STRING_TO_COLOR_INT", "Landroid/net/Uri;", "c", "g", "URI_TO_STRING", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "STRING_TO_URI", "", "ANY_TO_BOOLEAN", "", "", "NUMBER_TO_DOUBLE", "", "NUMBER_TO_INT", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "Converter", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ParsingConvertersKt {

    /* JADX INFO: renamed from: a */
    private static final Function1 f135629a = new Function1<Integer, String>() { // from class: com.yandex.div.internal.parser.ParsingConvertersKt$COLOR_INT_TO_STRING$1
        /* JADX INFO: renamed from: b */
        public final String m123471b(int i3) {
            return Color.m123112j(Color.m123106d(i3));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m123471b(((Number) obj).intValue());
        }
    };

    /* JADX INFO: renamed from: b */
    private static final Function1 f135630b = new Function1<Object, Integer>() { // from class: com.yandex.div.internal.parser.ParsingConvertersKt$STRING_TO_COLOR_INT$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Object obj) {
            if (obj instanceof String) {
                return Integer.valueOf(Color.f135379b.m123115b((String) obj));
            }
            if (obj instanceof Color) {
                return Integer.valueOf(((Color) obj).m123113k());
            }
            if (obj == null) {
                return null;
            }
            throw new ClassCastException("Received value of wrong type");
        }
    };

    /* JADX INFO: renamed from: c */
    private static final Function1 f135631c = new Function1<Uri, String>() { // from class: com.yandex.div.internal.parser.ParsingConvertersKt$URI_TO_STRING$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(Uri uri) {
            Intrinsics.m151744j(uri, "uri");
            String string = uri.toString();
            Intrinsics.m151743i(string, "uri.toString()");
            return string;
        }
    };

    /* JADX INFO: renamed from: d */
    private static final Function1 f135632d = new Function1<String, Uri>() { // from class: com.yandex.div.internal.parser.ParsingConvertersKt$STRING_TO_URI$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Uri invoke(String value) {
            Intrinsics.m151744j(value, "value");
            Uri uri = Uri.parse(value);
            Intrinsics.m151743i(uri, "parse(value)");
            return uri;
        }
    };

    /* JADX INFO: renamed from: e */
    private static final Function1 f135633e = new Function1<Object, Boolean>() { // from class: com.yandex.div.internal.parser.ParsingConvertersKt$ANY_TO_BOOLEAN$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object value) {
            Intrinsics.m151744j(value, "value");
            if (value instanceof Number) {
                return ConvertUtilsKt.m123529a((Number) value);
            }
            if (value instanceof Boolean) {
                return (Boolean) value;
            }
            throw new ClassCastException("Received value of wrong type");
        }
    };

    /* JADX INFO: renamed from: f */
    private static final Function1 f135634f = new Function1<Number, Double>() { // from class: com.yandex.div.internal.parser.ParsingConvertersKt$NUMBER_TO_DOUBLE$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Double invoke(Number n2) {
            Intrinsics.m151744j(n2, "n");
            return Double.valueOf(n2.doubleValue());
        }
    };

    /* JADX INFO: renamed from: g */
    private static final Function1 f135635g = new Function1<Number, Long>() { // from class: com.yandex.div.internal.parser.ParsingConvertersKt$NUMBER_TO_INT$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long invoke(Number n2) {
            Intrinsics.m151744j(n2, "n");
            return Long.valueOf(n2.longValue());
        }
    };

    /* JADX INFO: renamed from: a */
    public static final Function1 m123463a() {
        return f135633e;
    }

    /* JADX INFO: renamed from: b */
    public static final Function1 m123464b() {
        return f135629a;
    }

    /* JADX INFO: renamed from: c */
    public static final Function1 m123465c() {
        return f135634f;
    }

    /* JADX INFO: renamed from: d */
    public static final Function1 m123466d() {
        return f135635g;
    }

    /* JADX INFO: renamed from: e */
    public static final Function1 m123467e() {
        return f135630b;
    }

    /* JADX INFO: renamed from: f */
    public static final Function1 m123468f() {
        return f135632d;
    }

    /* JADX INFO: renamed from: g */
    public static final Function1 m123469g() {
        return f135631c;
    }
}
