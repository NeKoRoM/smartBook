package com.yandex.div.internal;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0000\u0018\u0000 \u00102\u00060\u0001j\u0002`\u0002:\u0002\u0011\u0012B!\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/internal/ComparisonFailure;", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "", PglCryptUtils.KEY_MESSAGE, "expected", "actual", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getExpected", "()Ljava/lang/String;", "c", "getActual", "getMessage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "ComparisonCompactor", "assertion_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ComparisonFailure extends AssertionError {

    /* JADX INFO: renamed from: d */
    private static final Companion f135463d = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String expected;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String actual;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/internal/ComparisonFailure$Companion;", "", "()V", "MAX_CONTEXT_LENGTH", "", "serialVersionUID", "", "assertion_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div/internal/ComparisonFailure$ComparisonCompactor;", "", "", "contextLength", "", "expected", "actual", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "source", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "f", "()V", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "e", "", "a", "()Z", PglCryptUtils.KEY_MESSAGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "Ljava/lang/String;", "prefix", "suffix", "Companion", "assertion_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class ComparisonCompactor {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int contextLength;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String expected;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String actual;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int prefix;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int suffix;

        public ComparisonCompactor(int i3, String str, String str2) {
            this.contextLength = i3;
            this.expected = str;
            this.actual = str2;
        }

        /* JADX INFO: renamed from: a */
        private final boolean m123232a() {
            return Intrinsics.m151739e(this.expected, this.actual);
        }

        /* JADX INFO: renamed from: c */
        private final String m123233c(String source) {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            String strSubstring = source.substring(this.prefix, (source.length() - this.suffix) + 1);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append(']');
            String string = sb.toString();
            if (this.prefix > 0) {
                string = m123234d() + string;
            }
            if (this.suffix <= 0) {
                return string;
            }
            return string + m123235e();
        }

        /* JADX INFO: renamed from: d */
        private final String m123234d() {
            String str = this.prefix > this.contextLength ? "..." : "";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str2 = this.expected;
            Intrinsics.m151741g(str2);
            String strSubstring = str2.substring(Math.max(0, this.prefix - this.contextLength), this.prefix);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            return sb.toString();
        }

        /* JADX INFO: renamed from: e */
        private final String m123235e() {
            String str = this.expected;
            Intrinsics.m151741g(str);
            int iMin = Math.min((str.length() - this.suffix) + 1 + this.contextLength, this.expected.length());
            String str2 = (this.expected.length() - this.suffix) + 1 < this.expected.length() - this.contextLength ? "..." : "";
            StringBuilder sb = new StringBuilder();
            String str3 = this.expected;
            String strSubstring = str3.substring((str3.length() - this.suffix) + 1, iMin);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append(str2);
            return sb.toString();
        }

        /* JADX INFO: renamed from: f */
        private final void m123236f() {
            this.prefix = 0;
            String str = this.expected;
            Intrinsics.m151741g(str);
            int length = str.length();
            String str2 = this.actual;
            Intrinsics.m151741g(str2);
            int iMin = Math.min(length, str2.length());
            while (true) {
                int i3 = this.prefix;
                if (i3 >= iMin || this.expected.charAt(i3) != this.actual.charAt(this.prefix)) {
                    return;
                } else {
                    this.prefix++;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        private final void m123237g() {
            String str = this.expected;
            Intrinsics.m151741g(str);
            int length = str.length() - 1;
            String str2 = this.actual;
            Intrinsics.m151741g(str2);
            int length2 = str2.length() - 1;
            while (true) {
                int i3 = this.prefix;
                if (length2 < i3 || length < i3 || this.expected.charAt(length) != this.actual.charAt(length2)) {
                    break;
                }
                length2--;
                length--;
            }
            this.suffix = this.expected.length() - length;
        }

        /* JADX INFO: renamed from: b */
        public final String m123238b(String message) {
            if (this.expected == null || this.actual == null || m123232a()) {
                String strM123226o = Assert.m123226o(message, this.expected, this.actual);
                Intrinsics.m151743i(strM123226o, "format(message, expected, actual)");
                return strM123226o;
            }
            m123236f();
            m123237g();
            String strM123226o2 = Assert.m123226o(message, m123233c(this.expected), m123233c(this.actual));
            Intrinsics.m151743i(strM123226o2, "format(message, expected, actual)");
            return strM123226o2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComparisonFailure(String str, String expected, String actual) {
        super(str);
        Intrinsics.m151744j(expected, "expected");
        Intrinsics.m151744j(actual, "actual");
        this.expected = expected;
        this.actual = actual;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return new ComparisonCompactor(20, this.expected, this.actual).m123238b(super.getMessage());
    }
}
