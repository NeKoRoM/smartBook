package kotlinx.serialization.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.internal.JavaStreamSerialReader;
import kotlinx.serialization.json.internal.JsonStreamsKt;
import kotlinx.serialization.json.internal.JsonToJavaStreamWriter;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0006\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/SerializationStrategy;", "serializer", "value", "Ljava/io/OutputStream;", "stream", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;Ljava/io/OutputStream;)V", "Lkotlinx/serialization/DeserializationStrategy;", "deserializer", "Ljava/io/InputStream;", "a", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/DeserializationStrategy;Ljava/io/InputStream;)Ljava/lang/Object;", "kotlinx-serialization-json"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class JvmStreamsKt {
    /* JADX INFO: renamed from: a */
    public static final Object m160477a(Json json, DeserializationStrategy deserializer, InputStream stream) {
        Intrinsics.m151744j(json, "<this>");
        Intrinsics.m151744j(deserializer, "deserializer");
        Intrinsics.m151744j(stream, "stream");
        JavaStreamSerialReader javaStreamSerialReader = new JavaStreamSerialReader(stream);
        try {
            return JsonStreamsKt.m160670a(json, deserializer, javaStreamSerialReader);
        } finally {
            javaStreamSerialReader.m160626b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m160478b(Json json, SerializationStrategy serializer, Object obj, OutputStream stream) throws IOException {
        Intrinsics.m151744j(json, "<this>");
        Intrinsics.m151744j(serializer, "serializer");
        Intrinsics.m151744j(stream, "stream");
        JsonToJavaStreamWriter jsonToJavaStreamWriter = new JsonToJavaStreamWriter(stream);
        try {
            JsonStreamsKt.m160671b(json, jsonToJavaStreamWriter, serializer, obj);
        } finally {
            jsonToJavaStreamWriter.m160677g();
        }
    }
}
