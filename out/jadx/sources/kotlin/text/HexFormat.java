package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, m150671d2 = {"Lkotlin/text/HexFormat;", "", "", "upperCase", "Lkotlin/text/HexFormat$BytesHexFormat;", "bytes", "Lkotlin/text/HexFormat$NumberHexFormat;", "number", "<init>", "(ZLkotlin/text/HexFormat$BytesHexFormat;Lkotlin/text/HexFormat$NumberHexFormat;)V", "", "toString", "()Ljava/lang/String;", "a", "Z", "getUpperCase", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/text/HexFormat$BytesHexFormat;", "getBytes", "()Lkotlin/text/HexFormat$BytesHexFormat;", "c", "Lkotlin/text/HexFormat$NumberHexFormat;", "getNumber", "()Lkotlin/text/HexFormat$NumberHexFormat;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Builder", "BytesHexFormat", "Companion", "NumberHexFormat", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalStdlibApi
public final class HexFormat {

    /* JADX INFO: renamed from: e */
    private static final HexFormat f180500e;

    /* JADX INFO: renamed from: f */
    private static final HexFormat f180501f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean upperCase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BytesHexFormat bytes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final NumberHexFormat number;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lkotlin/text/HexFormat$Builder;", "", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Builder {
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 .2\u00020\u0001:\u0002/0B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\rR\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u001a\u0010-\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&¨\u00061"}, m150671d2 = {"Lkotlin/text/HexFormat$BytesHexFormat;", "", "", "bytesPerLine", "bytesPerGroup", "", "groupSeparator", "byteSeparator", "bytePrefix", "byteSuffix", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "indent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "a", "I", "getBytesPerLine", "()I", "getBytesPerGroup", "c", "Ljava/lang/String;", "getGroupSeparator", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getByteSeparator", "e", "getBytePrefix", "f", "getByteSuffix", "", "g", "Z", "getNoLineAndGroupSeparator$kotlin_stdlib", "()Z", "noLineAndGroupSeparator", "h", "getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib", "shortByteSeparatorNoPrefixAndSuffix", "i", "getIgnoreCase$kotlin_stdlib", "ignoreCase", "j", "Builder", "Companion", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class BytesHexFormat {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: k */
        private static final BytesHexFormat f180506k = new BytesHexFormat(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int bytesPerLine;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int bytesPerGroup;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String groupSeparator;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String byteSeparator;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String bytePrefix;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String byteSuffix;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean noLineAndGroupSeparator;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final boolean shortByteSeparatorNoPrefixAndSuffix;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final boolean ignoreCase;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class Builder {
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$BytesHexFormat;", "Default", "Lkotlin/text/HexFormat$BytesHexFormat;", "a", "()Lkotlin/text/HexFormat$BytesHexFormat;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final BytesHexFormat m157882a() {
                return BytesHexFormat.f180506k;
            }
        }

        public BytesHexFormat(int i3, int i4, String groupSeparator, String byteSeparator, String bytePrefix, String byteSuffix) {
            Intrinsics.m151744j(groupSeparator, "groupSeparator");
            Intrinsics.m151744j(byteSeparator, "byteSeparator");
            Intrinsics.m151744j(bytePrefix, "bytePrefix");
            Intrinsics.m151744j(byteSuffix, "byteSuffix");
            this.bytesPerLine = i3;
            this.bytesPerGroup = i4;
            this.groupSeparator = groupSeparator;
            this.byteSeparator = byteSeparator;
            this.bytePrefix = bytePrefix;
            this.byteSuffix = byteSuffix;
            this.noLineAndGroupSeparator = i3 == Integer.MAX_VALUE && i4 == Integer.MAX_VALUE;
            this.shortByteSeparatorNoPrefixAndSuffix = bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1;
            this.ignoreCase = HexFormatKt.m157887b(groupSeparator) || HexFormatKt.m157887b(byteSeparator) || HexFormatKt.m157887b(bytePrefix) || HexFormatKt.m157887b(byteSuffix);
        }

        /* JADX INFO: renamed from: b */
        public final StringBuilder m157881b(StringBuilder sb, String indent) {
            Intrinsics.m151744j(sb, "sb");
            Intrinsics.m151744j(indent, "indent");
            sb.append(indent);
            sb.append("bytesPerLine = ");
            sb.append(this.bytesPerLine);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(StringUtils.COMMA);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("bytesPerGroup = ");
            sb.append(this.bytesPerGroup);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(StringUtils.COMMA);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("groupSeparator = \"");
            sb.append(this.groupSeparator);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append("\",");
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("byteSeparator = \"");
            sb.append(this.byteSeparator);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append("\",");
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("bytePrefix = \"");
            sb.append(this.bytePrefix);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append("\",");
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("byteSuffix = \"");
            sb.append(this.byteSuffix);
            sb.append("\"");
            return sb;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("BytesHexFormat(");
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            StringBuilder sbM157881b = m157881b(sb, "    ");
            sbM157881b.append('\n');
            Intrinsics.m151743i(sbM157881b, "append(...)");
            sb.append(")");
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 *2\u00020\u0001:\u0002+,B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00060\rj\u0002`\u000e2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001a\u0010&\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001aR\u001a\u0010)\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001a¨\u0006-"}, m150671d2 = {"Lkotlin/text/HexFormat$NumberHexFormat;", "", "", "prefix", "suffix", "", "removeLeadingZeros", "", "minLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "toString", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "indent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "a", "Ljava/lang/String;", "getPrefix", "getSuffix", "c", "Z", "getRemoveLeadingZeros", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getMinLength", "()I", "getMinLength$annotations", "()V", "e", "isDigitsOnly$kotlin_stdlib", "isDigitsOnly", "f", "isDigitsOnlyAndNoPadding$kotlin_stdlib", "isDigitsOnlyAndNoPadding", "g", "getIgnoreCase$kotlin_stdlib", "ignoreCase", "h", "Builder", "Companion", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class NumberHexFormat {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: i */
        private static final NumberHexFormat f180517i = new NumberHexFormat("", "", false, 1);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String prefix;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String suffix;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean removeLeadingZeros;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int minLength;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final boolean isDigitsOnly;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final boolean isDigitsOnlyAndNoPadding;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean ignoreCase;

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        @SourceDebugExtension
        public static final class Builder {
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$NumberHexFormat;", "Default", "Lkotlin/text/HexFormat$NumberHexFormat;", "a", "()Lkotlin/text/HexFormat$NumberHexFormat;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final NumberHexFormat m157885a() {
                return NumberHexFormat.f180517i;
            }
        }

        public NumberHexFormat(String prefix, String suffix, boolean z2, int i3) {
            Intrinsics.m151744j(prefix, "prefix");
            Intrinsics.m151744j(suffix, "suffix");
            this.prefix = prefix;
            this.suffix = suffix;
            this.removeLeadingZeros = z2;
            this.minLength = i3;
            boolean z3 = prefix.length() == 0 && suffix.length() == 0;
            this.isDigitsOnly = z3;
            this.isDigitsOnlyAndNoPadding = z3 && i3 == 1;
            this.ignoreCase = HexFormatKt.m157887b(prefix) || HexFormatKt.m157887b(suffix);
        }

        /* JADX INFO: renamed from: b */
        public final StringBuilder m157884b(StringBuilder sb, String indent) {
            Intrinsics.m151744j(sb, "sb");
            Intrinsics.m151744j(indent, "indent");
            sb.append(indent);
            sb.append("prefix = \"");
            sb.append(this.prefix);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append("\",");
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("suffix = \"");
            sb.append(this.suffix);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append("\",");
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("removeLeadingZeros = ");
            sb.append(this.removeLeadingZeros);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(',');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(indent);
            sb.append("minLength = ");
            sb.append(this.minLength);
            return sb;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberHexFormat(");
            Intrinsics.m151743i(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m151743i(sb, "append(...)");
            StringBuilder sbM157884b = m157884b(sb, "    ");
            sbM157884b.append('\n');
            Intrinsics.m151743i(sbM157884b, "append(...)");
            sb.append(")");
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            return string;
        }
    }

    static {
        BytesHexFormat.Companion companion = BytesHexFormat.INSTANCE;
        BytesHexFormat bytesHexFormatM157882a = companion.m157882a();
        NumberHexFormat.Companion companion2 = NumberHexFormat.INSTANCE;
        f180500e = new HexFormat(false, bytesHexFormatM157882a, companion2.m157885a());
        f180501f = new HexFormat(true, companion.m157882a(), companion2.m157885a());
    }

    public HexFormat(boolean z2, BytesHexFormat bytes, NumberHexFormat number) {
        Intrinsics.m151744j(bytes, "bytes");
        Intrinsics.m151744j(number, "number");
        this.upperCase = z2;
        this.bytes = bytes;
        this.number = number;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(");
        Intrinsics.m151743i(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append(...)");
        sb.append("    upperCase = ");
        sb.append(this.upperCase);
        Intrinsics.m151743i(sb, "append(...)");
        sb.append(StringUtils.COMMA);
        Intrinsics.m151743i(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append(...)");
        sb.append("    bytes = BytesHexFormat(");
        Intrinsics.m151743i(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append(...)");
        StringBuilder sbM157881b = this.bytes.m157881b(sb, "        ");
        sbM157881b.append('\n');
        Intrinsics.m151743i(sbM157881b, "append(...)");
        sb.append("    ),");
        Intrinsics.m151743i(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append(...)");
        sb.append("    number = NumberHexFormat(");
        Intrinsics.m151743i(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append(...)");
        StringBuilder sbM157884b = this.number.m157884b(sb, "        ");
        sbM157884b.append('\n');
        Intrinsics.m151743i(sbM157884b, "append(...)");
        sb.append("    )");
        Intrinsics.m151743i(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m151743i(sb, "append(...)");
        sb.append(")");
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
