package com.yandex.div.internal.parser;

import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0003\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0003\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0003\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0003¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/internal/parser/TypeHelper;", "", "a", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_BOOLEAN", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "TYPE_HELPER_INT", "", "c", "TYPE_HELPER_STRING", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "TYPE_HELPER_DOUBLE", "Landroid/net/Uri;", "e", "TYPE_HELPER_URI", "", "f", "TYPE_HELPER_COLOR", "Lorg/json/JSONArray;", "g", "TYPE_HELPER_JSON_ARRAY", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TypeHelpersKt {

    /* JADX INFO: renamed from: a */
    public static final TypeHelper f135651a = new TypeHelper<Boolean>() { // from class: com.yandex.div.internal.parser.TypeHelpersKt$TYPE_HELPER_BOOLEAN$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean typeDefault;

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: b */
        public boolean mo123480b(Object value) {
            Intrinsics.m151744j(value, "value");
            return value instanceof Boolean;
        }

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean getTypeDefault() {
            return Boolean.valueOf(this.typeDefault);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final TypeHelper f135652b = new TypeHelper<Long>() { // from class: com.yandex.div.internal.parser.TypeHelpersKt$TYPE_HELPER_INT$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long typeDefault;

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: b */
        public boolean mo123480b(Object value) {
            Intrinsics.m151744j(value, "value");
            return value instanceof Long;
        }

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long getTypeDefault() {
            return Long.valueOf(this.typeDefault);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final TypeHelper f135653c = new TypeHelper<String>() { // from class: com.yandex.div.internal.parser.TypeHelpersKt$TYPE_HELPER_STRING$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String typeDefault = "";

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: b */
        public boolean mo123480b(Object value) {
            Intrinsics.m151744j(value, "value");
            return value instanceof String;
        }

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getTypeDefault() {
            return this.typeDefault;
        }
    };

    /* JADX INFO: renamed from: d */
    public static final TypeHelper f135654d = new TypeHelper<Double>() { // from class: com.yandex.div.internal.parser.TypeHelpersKt$TYPE_HELPER_DOUBLE$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final double typeDefault;

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: b */
        public boolean mo123480b(Object value) {
            Intrinsics.m151744j(value, "value");
            return value instanceof Double;
        }

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Double getTypeDefault() {
            return Double.valueOf(this.typeDefault);
        }
    };

    /* JADX INFO: renamed from: e */
    public static final TypeHelper f135655e = new TypeHelper<Uri>() { // from class: com.yandex.div.internal.parser.TypeHelpersKt$TYPE_HELPER_URI$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Uri typeDefault = Uri.EMPTY;

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: b */
        public boolean mo123480b(Object value) {
            Intrinsics.m151744j(value, "value");
            return value instanceof Uri;
        }

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: c, reason: from getter */
        public Uri getTypeDefault() {
            return this.typeDefault;
        }
    };

    /* JADX INFO: renamed from: f */
    public static final TypeHelper f135656f = new TypeHelper<Integer>() { // from class: com.yandex.div.internal.parser.TypeHelpersKt$TYPE_HELPER_COLOR$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int typeDefault = -16777216;

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: b */
        public boolean mo123480b(Object value) {
            Intrinsics.m151744j(value, "value");
            return value instanceof Integer;
        }

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer getTypeDefault() {
            return Integer.valueOf(this.typeDefault);
        }
    };

    /* JADX INFO: renamed from: g */
    public static final TypeHelper f135657g = new TypeHelper<JSONArray>() { // from class: com.yandex.div.internal.parser.TypeHelpersKt$TYPE_HELPER_JSON_ARRAY$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final JSONArray typeDefault = new JSONArray();

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: b */
        public boolean mo123480b(Object value) {
            Intrinsics.m151744j(value, "value");
            return value instanceof JSONArray;
        }

        @Override // com.yandex.div.internal.parser.TypeHelper
        /* JADX INFO: renamed from: c, reason: from getter */
        public JSONArray getTypeDefault() {
            return this.typeDefault;
        }
    };
}
