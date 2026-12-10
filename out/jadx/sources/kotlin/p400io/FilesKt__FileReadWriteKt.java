package kotlin.p400io;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import okio.Segment;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011*\u00020\u0006H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a>\u0010 \u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\u0004\b \u0010!\u001a!\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$¨\u0006%"}, m150671d2 = {"Ljava/io/File;", "", "array", "", "j", "(Ljava/io/File;[B)V", "Ljava/nio/charset/Charset;", C13832nb.f102271M, "", "h", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;", "text", CampaignEx.JSON_KEY_AD_K, "(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Ljava/io/OutputStream;", "m", "(Ljava/io/OutputStream;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Ljava/nio/charset/CharsetEncoder;", "kotlin.jvm.PlatformType", "e", "(Ljava/nio/charset/Charset;)Ljava/nio/charset/CharsetEncoder;", "", "chunkSize", "encoder", "Ljava/nio/ByteBuffer;", "c", "(ILjava/nio/charset/CharsetEncoder;)Ljava/nio/ByteBuffer;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V", "", "f", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/util/List;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/io/FilesKt")
@SourceDebugExtension
public class FilesKt__FileReadWriteKt extends FilesKt__FilePathComponentsKt {
    /* JADX INFO: renamed from: c */
    public static final ByteBuffer m151497c(int i3, CharsetEncoder encoder) {
        Intrinsics.m151744j(encoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3 * ((int) Math.ceil(encoder.maxBytesPerChar())));
        Intrinsics.m151743i(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: d */
    public static final void m151498d(File file, Charset charset, Function1 action) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(charset, "charset");
        Intrinsics.m151744j(action, "action");
        TextStreamsKt.m151521c(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), action);
    }

    /* JADX INFO: renamed from: e */
    public static final CharsetEncoder m151499e(Charset charset) {
        Intrinsics.m151744j(charset, "<this>");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    /* JADX INFO: renamed from: f */
    public static final List m151500f(File file, Charset charset) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(charset, "charset");
        final ArrayList arrayList = new ArrayList();
        m151498d(file, charset, new Function1<String, Unit>() { // from class: kotlin.io.FilesKt__FileReadWriteKt$readLines$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String it) {
                Intrinsics.m151744j(it, "it");
                arrayList.add(it);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ List m151501g(File file, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m151500f(file, charset);
    }

    /* JADX INFO: renamed from: h */
    public static String m151502h(File file, Charset charset) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM151523e = TextStreamsKt.m151523e(inputStreamReader);
            CloseableKt.m151481a(inputStreamReader, null);
            return strM151523e;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ String m151503i(File file, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return FilesKt.m151502h(file, charset);
    }

    /* JADX INFO: renamed from: j */
    public static void m151504j(File file, byte[] array) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(array);
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m151505k(File file, String text, Charset charset) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m151507m(fileOutputStream, text, charset);
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m151506l(File file, String str, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        FilesKt.m151505k(file, str, charset);
    }

    /* JADX INFO: renamed from: m */
    public static final void m151507m(OutputStream outputStream, String text, Charset charset) throws IOException {
        Intrinsics.m151744j(outputStream, "<this>");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(charset, "charset");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            Intrinsics.m151743i(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderM151499e = m151499e(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(Segment.SIZE);
        Intrinsics.m151741g(charsetEncoderM151499e);
        ByteBuffer byteBufferM151497c = m151497c(Segment.SIZE, charsetEncoderM151499e);
        int i3 = 0;
        int i4 = 0;
        while (i3 < text.length()) {
            int iMin = Math.min(8192 - i4, text.length() - i3);
            int i5 = i3 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            Intrinsics.m151743i(cArrArray, "array(...)");
            text.getChars(i3, i5, cArrArray, i4);
            charBufferAllocate.limit(iMin + i4);
            i4 = 1;
            if (!charsetEncoderM151499e.encode(charBufferAllocate, byteBufferM151497c, i5 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream.write(byteBufferM151497c.array(), 0, byteBufferM151497c.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i4 = 0;
            }
            charBufferAllocate.clear();
            byteBufferM151497c.clear();
            i3 = i5;
        }
    }
}
