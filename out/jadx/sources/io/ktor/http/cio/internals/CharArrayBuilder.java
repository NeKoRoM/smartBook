package io.ktor.http.cio.internals;

import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001JB\u0017\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b&\u0010\rJ\u001f\u0010'\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0011J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010+H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010%J\u001b\u00100\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u00101J-\u00100\u001a\u00060\u0002j\u0002`\u00032\b\u0010/\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u00102J\u001d\u00100\u001a\u00060\u0002j\u0002`\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b0\u00103J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010BR\u0016\u0010E\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010DR\u0016\u0010G\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010FR$\u0010\u001d\u001a\u00020\t2\u0006\u0010H\u001a\u00020\t8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b&\u0010F\u001a\u0004\bI\u0010%¨\u0006K"}, m150671d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder;", "", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "Lio/ktor/utils/io/pool/ObjectPool;", "", "pool", "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "", "index", "", "j", "(I)C", "startIndex", "endIndex", "g", "(II)Ljava/lang/CharSequence;", "f", "(I)[C", "", TtmlNode.TAG_P, "(I)Ljava/lang/Void;", "m", "()[C", "e", "start", "other", "otherStart", "length", "", C13832nb.f102296q, "(ILjava/lang/CharSequence;II)Z", TtmlNode.END, "l", "(II)I", "h", "()I", "i", "subSequence", "", "toString", "()Ljava/lang/String;", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "value", "append", "(C)Ljava/lang/Appendable;", "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "", "o", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/pool/ObjectPool;", "getPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "", "c", "Ljava/util/List;", "buffers", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "[C", "current", "Ljava/lang/String;", "stringified", "Z", "released", "I", "remaining", "<set-?>", CampaignEx.JSON_KEY_AD_K, "SubSequenceImpl", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CharArrayBuilder implements CharSequence, Appendable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ObjectPool pool;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List buffers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private char[] current;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String stringified;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean released;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int remaining;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int length;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\u0018\u0010 \u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018¨\u0006\""}, m150671d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder$SubSequenceImpl;", "", "", "start", TtmlNode.END, "<init>", "(Lio/ktor/http/cio/internals/CharArrayBuilder;II)V", "index", "", "a", "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getStart", "c", "getEnd", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "stringified", "length", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private final class SubSequenceImpl implements CharSequence {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int start;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int end;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private String stringified;

        public SubSequenceImpl(int i3, int i4) {
            this.start = i3;
            this.end = i4;
        }

        /* JADX INFO: renamed from: a */
        public char m147446a(int index) {
            int i3 = this.start + index;
            if (index < 0) {
                throw new IllegalArgumentException(("index is negative: " + index).toString());
            }
            if (i3 < this.end) {
                return CharArrayBuilder.this.m147438j(i3);
            }
            throw new IllegalArgumentException(("index (" + index + ") should be less than length (" + length() + ')').toString());
        }

        /* JADX INFO: renamed from: b */
        public int m147447b() {
            return this.end - this.start;
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ char charAt(int i3) {
            return m147446a(i3);
        }

        public boolean equals(Object other) {
            if (!(other instanceof CharSequence)) {
                return false;
            }
            CharSequence charSequence = (CharSequence) other;
            if (charSequence.length() != length()) {
                return false;
            }
            return CharArrayBuilder.this.m147441n(this.start, charSequence, 0, length());
        }

        public int hashCode() {
            String str = this.stringified;
            return str != null ? str.hashCode() : CharArrayBuilder.this.m147439l(this.start, this.end);
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ int length() {
            return m147447b();
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int startIndex, int endIndex) {
            if (startIndex < 0) {
                throw new IllegalArgumentException(("start is negative: " + startIndex).toString());
            }
            if (startIndex > endIndex) {
                throw new IllegalArgumentException(("start (" + startIndex + ") should be less or equal to end (" + endIndex + ')').toString());
            }
            int i3 = this.end;
            int i4 = this.start;
            if (endIndex <= i3 - i4) {
                return startIndex == endIndex ? "" : CharArrayBuilder.this.new SubSequenceImpl(startIndex + i4, i4 + endIndex);
            }
            throw new IllegalArgumentException(("end should be less than length (" + length() + ')').toString());
        }

        @Override // java.lang.CharSequence
        public String toString() {
            String str = this.stringified;
            if (str != null) {
                return str;
            }
            String string = CharArrayBuilder.this.m147436g(this.start, this.end).toString();
            this.stringified = string;
            return string;
        }
    }

    public CharArrayBuilder(ObjectPool pool) {
        Intrinsics.m151744j(pool, "pool");
        this.pool = pool;
    }

    public /* synthetic */ CharArrayBuilder(ObjectPool objectPool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? CharArrayPoolKt.m147449a() : objectPool);
    }

    /* JADX INFO: renamed from: e */
    private final char[] m147434e() {
        char[] cArr = (char[]) this.pool.mo147450E1();
        char[] cArr2 = this.current;
        this.current = cArr;
        this.remaining = cArr.length;
        this.released = false;
        if (cArr2 != null) {
            List list = this.buffers;
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                this.buffers = arrayList;
                arrayList.add(cArr2);
                list2 = arrayList;
            }
            list2.add(cArr);
        }
        return cArr;
    }

    /* JADX INFO: renamed from: f */
    private final char[] m147435f(int index) {
        List list = this.buffers;
        if (list != null) {
            char[] cArr = this.current;
            Intrinsics.m151741g(cArr);
            return (char[]) list.get(index / cArr.length);
        }
        if (index >= 2048) {
            m147442p(index);
            throw new KotlinNothingValueException();
        }
        char[] cArr2 = this.current;
        if (cArr2 != null) {
            return cArr2;
        }
        m147442p(index);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final CharSequence m147436g(int startIndex, int endIndex) {
        if (startIndex == endIndex) {
            return "";
        }
        StringBuilder sb = new StringBuilder(endIndex - startIndex);
        for (int i3 = startIndex - (startIndex % C13781a.f101803n); i3 < endIndex; i3 += C13781a.f101803n) {
            char[] cArrM147435f = m147435f(i3);
            int iMin = Math.min(endIndex - i3, C13781a.f101803n);
            for (int iMax = Math.max(0, startIndex - i3); iMax < iMin; iMax++) {
                sb.append(cArrM147435f[iMax]);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: h */
    private final int m147437h() {
        char[] cArr = this.current;
        Intrinsics.m151741g(cArr);
        return cArr.length - this.remaining;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final char m147438j(int index) {
        char[] cArrM147435f = m147435f(index);
        char[] cArr = this.current;
        Intrinsics.m151741g(cArr);
        return cArrM147435f[index % cArr.length];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final int m147439l(int start, int end) {
        int iM147438j = 0;
        while (start < end) {
            iM147438j = (iM147438j * 31) + m147438j(start);
            start++;
        }
        return iM147438j;
    }

    /* JADX INFO: renamed from: m */
    private final char[] m147440m() {
        if (this.remaining == 0) {
            return m147434e();
        }
        char[] cArr = this.current;
        Intrinsics.m151741g(cArr);
        return cArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final boolean m147441n(int start, CharSequence other, int otherStart, int length) {
        for (int i3 = 0; i3 < length; i3++) {
            if (m147438j(start + i3) != other.charAt(otherStart + i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    private final Void m147442p(int index) {
        if (this.released) {
            throw new IllegalStateException("Buffer is already released");
        }
        throw new IndexOutOfBoundsException(index + " is not in range [0; " + m147437h() + ')');
    }

    @Override // java.lang.Appendable
    public Appendable append(char value) {
        char[] cArrM147440m = m147440m();
        char[] cArr = this.current;
        Intrinsics.m151741g(cArr);
        int length = cArr.length;
        int i3 = this.remaining;
        cArrM147440m[length - i3] = value;
        this.stringified = null;
        this.remaining = i3 - 1;
        this.length = length() + 1;
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence value) {
        return value == null ? this : append(value, 0, value.length());
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence value, int startIndex, int endIndex) {
        if (value == null) {
            return this;
        }
        int i3 = startIndex;
        while (i3 < endIndex) {
            char[] cArrM147440m = m147440m();
            int length = cArrM147440m.length;
            int i4 = this.remaining;
            int i5 = length - i4;
            int iMin = Math.min(endIndex - i3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                cArrM147440m[i5 + i6] = value.charAt(i3 + i6);
            }
            i3 += iMin;
            this.remaining -= iMin;
        }
        this.stringified = null;
        this.length = length() + (endIndex - startIndex);
        return this;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i3) {
        return m147443i(i3);
    }

    public boolean equals(Object other) {
        if (!(other instanceof CharSequence)) {
            return false;
        }
        CharSequence charSequence = (CharSequence) other;
        if (length() != charSequence.length()) {
            return false;
        }
        return m147441n(0, charSequence, 0, length());
    }

    public int hashCode() {
        String str = this.stringified;
        return str != null ? str.hashCode() : m147439l(0, length());
    }

    /* JADX INFO: renamed from: i */
    public char m147443i(int index) {
        if (index < 0) {
            throw new IllegalArgumentException(("index is negative: " + index).toString());
        }
        if (index < length()) {
            return m147438j(index);
        }
        throw new IllegalArgumentException(("index " + index + " is not in range [0, " + length() + ')').toString());
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public int getLength() {
        return this.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    /* JADX INFO: renamed from: o */
    public final void m147445o() {
        List list = this.buffers;
        if (list != null) {
            this.current = null;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.pool.mo148996J0(list.get(i3));
            }
        } else {
            char[] cArr = this.current;
            if (cArr != null) {
                this.pool.mo148996J0(cArr);
            }
            this.current = null;
        }
        this.released = true;
        this.buffers = null;
        this.stringified = null;
        this.length = 0;
        this.remaining = 0;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int startIndex, int endIndex) {
        if (startIndex > endIndex) {
            throw new IllegalArgumentException(("startIndex (" + startIndex + ") should be less or equal to endIndex (" + endIndex + ')').toString());
        }
        if (startIndex < 0) {
            throw new IllegalArgumentException(("startIndex is negative: " + startIndex).toString());
        }
        if (endIndex <= length()) {
            return new SubSequenceImpl(startIndex, endIndex);
        }
        throw new IllegalArgumentException(("endIndex (" + endIndex + ") is greater than length (" + length() + ')').toString());
    }

    @Override // java.lang.CharSequence
    public String toString() {
        String str = this.stringified;
        if (str != null) {
            return str;
        }
        String string = m147436g(0, length()).toString();
        this.stringified = string;
        return string;
    }
}
