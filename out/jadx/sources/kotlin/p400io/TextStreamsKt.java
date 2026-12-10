package kotlin.p400io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Ljava/io/Reader;", "Lkotlin/Function1;", "", "", "action", "c", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)V", "Ljava/io/BufferedReader;", "Lkotlin/sequences/Sequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/io/BufferedReader;)Lkotlin/sequences/Sequence;", "e", "(Ljava/io/Reader;)Ljava/lang/String;", "Ljava/io/Writer;", "out", "", "bufferSize", "", "a", "(Ljava/io/Reader;Ljava/io/Writer;I)J", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class TextStreamsKt {
    /* JADX INFO: renamed from: a */
    public static final long m151519a(Reader reader, Writer out, int i3) throws IOException {
        Intrinsics.m151744j(reader, "<this>");
        Intrinsics.m151744j(out, "out");
        char[] cArr = new char[i3];
        int i4 = reader.read(cArr);
        long j3 = 0;
        while (i4 >= 0) {
            out.write(cArr, 0, i4);
            j3 += (long) i4;
            i4 = reader.read(cArr);
        }
        return j3;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m151520b(Reader reader, Writer writer, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = Segment.SIZE;
        }
        return m151519a(reader, writer, i3);
    }

    /* JADX INFO: renamed from: c */
    public static final void m151521c(Reader reader, Function1 action) {
        Intrinsics.m151744j(reader, "<this>");
        Intrinsics.m151744j(action, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, Segment.SIZE);
        try {
            Iterator f182958a = m151522d(bufferedReader).getF180295a();
            while (f182958a.hasNext()) {
                action.invoke(f182958a.next());
            }
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Sequence m151522d(BufferedReader bufferedReader) {
        Intrinsics.m151744j(bufferedReader, "<this>");
        return SequencesKt.m157780d(new LinesSequence(bufferedReader));
    }

    /* JADX INFO: renamed from: e */
    public static final String m151523e(Reader reader) {
        Intrinsics.m151744j(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        m151520b(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
