package com.yandex.div.core.util.mask;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.PatternSyntaxException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\b \u0018\u00002\u00020\u0001:\u0003Z[\\B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fH\u0004¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u000fH\u0004¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fH\u0004¢\u0006\u0004\b,\u0010-J+\u0010/\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000fH\u0004¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b1\u00102J\u001b\u00106\u001a\u00020\u00162\n\u00105\u001a\u000603j\u0002`4H&¢\u0006\u0004\b6\u00107R$\u0010<\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u001d\u00109\u001a\u0004\b:\u0010;R&\u0010D\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020?0=8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR(\u0010L\u001a\b\u0012\u0004\u0012\u00020F0E8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\n\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010R\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0011\u0010U\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0011\u0010W\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bV\u0010TR\u0014\u0010Y\u001a\u00020\u000f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bX\u0010O¨\u0006]"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/BaseInputMask;", "", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", "initialMaskData", "<init>", "(Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;)V", "Lcom/yandex/div/core/util/mask/TextDiff;", "textDiff", "", "newValue", "c", "(Lcom/yandex/div/core/util/mask/TextDiff;Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/util/mask/TextDiff;)Ljava/lang/String;", "string", "", "start", "g", "(Ljava/lang/String;I)I", "newMaskData", "", "restoreValue", "", "y", "(Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;Z)V", "newRawValue", "s", "(Ljava/lang/String;)V", C14170v8.h.f104147L, "a", "(Ljava/lang/String;Ljava/lang/Integer;)V", "t", "(Lcom/yandex/div/core/util/mask/TextDiff;Ljava/lang/String;)I", "h", "(Lcom/yandex/div/core/util/mask/TextDiff;)V", TtmlNode.END, "i", "(II)V", "tailStart", "e", "(Lcom/yandex/div/core/util/mask/TextDiff;I)V", "substring", "f", "(Ljava/lang/String;I)Ljava/lang/String;", "j", "(II)Ljava/lang/String;", "count", "u", "(Ljava/lang/String;ILjava/lang/Integer;)V", CampaignEx.JSON_KEY_AD_K, "(I)I", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "r", "(Ljava/lang/Exception;)V", "<set-?>", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", "o", "()Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", "maskData", "", "", "Lkotlin/text/Regex;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "getFilters", "()Ljava/util/Map;", "filters", "", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar;", "Ljava/util/List;", "m", "()Ljava/util/List;", "x", "(Ljava/util/List;)V", "destructedValue", "I", "l", "()I", "w", "(I)V", "cursorPosition", TtmlNode.TAG_P, "()Ljava/lang/String;", "rawValue", CampaignEx.JSON_KEY_AD_Q, "value", C13832nb.f102296q, "firstEmptyHolderIndex", "MaskChar", "MaskData", "MaskKey", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class BaseInputMask {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MaskData maskData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map filters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    protected List destructedValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int cursorPosition;

    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar;", "", "()V", "Dynamic", "Static", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar$Dynamic;", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar$Static;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class MaskChar {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar$Dynamic;", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar;", "", "char", "Lkotlin/text/Regex;", "filter", "placeholder", "<init>", "(Ljava/lang/Character;Lkotlin/text/Regex;C)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Character;", "()Ljava/lang/Character;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Character;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/text/Regex;", "()Lkotlin/text/Regex;", "c", "C", "()C", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Dynamic extends MaskChar {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private Character char;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final Regex filter;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final char placeholder;

            public Dynamic(Character ch, Regex regex, char c3) {
                super(null);
                this.char = ch;
                this.filter = regex;
                this.placeholder = c3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Character getChar() {
                return this.char;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Regex getFilter() {
                return this.filter;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final char getPlaceholder() {
                return this.placeholder;
            }

            /* JADX INFO: renamed from: d */
            public final void m120853d(Character ch) {
                this.char = ch;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Dynamic)) {
                    return false;
                }
                Dynamic dynamic = (Dynamic) other;
                return Intrinsics.m151739e(this.char, dynamic.char) && Intrinsics.m151739e(this.filter, dynamic.filter) && this.placeholder == dynamic.placeholder;
            }

            public int hashCode() {
                Character ch = this.char;
                int iHashCode = (ch == null ? 0 : ch.hashCode()) * 31;
                Regex regex = this.filter;
                return ((iHashCode + (regex != null ? regex.hashCode() : 0)) * 31) + this.placeholder;
            }

            public String toString() {
                return "Dynamic(char=" + this.char + ", filter=" + this.filter + ", placeholder=" + this.placeholder + ')';
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar$Static;", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskChar;", "", "char", "<init>", "(C)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "C", "()C", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Static extends MaskChar {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final char char;

            public Static(char c3) {
                super(null);
                this.char = c3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final char getChar() {
                return this.char;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Static) && this.char == ((Static) other).char;
            }

            public int hashCode() {
                return this.char;
            }

            public String toString() {
                return "Static(char=" + this.char + ')';
            }
        }

        private MaskChar() {
        }

        public /* synthetic */ MaskChar(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", "", "", "pattern", "", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskKey;", "decoding", "", "alwaysVisible", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "Z", "()Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class MaskData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String pattern;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List decoding;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean alwaysVisible;

        public MaskData(String pattern, List decoding, boolean z2) {
            Intrinsics.m151744j(pattern, "pattern");
            Intrinsics.m151744j(decoding, "decoding");
            this.pattern = pattern;
            this.decoding = decoding;
            this.alwaysVisible = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAlwaysVisible() {
            return this.alwaysVisible;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getDecoding() {
            return this.decoding;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPattern() {
            return this.pattern;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskData)) {
                return false;
            }
            MaskData maskData = (MaskData) other;
            return Intrinsics.m151739e(this.pattern, maskData.pattern) && Intrinsics.m151739e(this.decoding, maskData.decoding) && this.alwaysVisible == maskData.alwaysVisible;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = ((this.pattern.hashCode() * 31) + this.decoding.hashCode()) * 31;
            boolean z2 = this.alwaysVisible;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public String toString() {
            return "MaskData(pattern=" + this.pattern + ", decoding=" + this.decoding + ", alwaysVisible=" + this.alwaysVisible + ')';
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/BaseInputMask$MaskKey;", "", "", C14170v8.h.f104159W, "", "filter", "placeholder", "<init>", "(CLjava/lang/String;C)V", "a", "C", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()C", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class MaskKey {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final char key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String filter;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final char placeholder;

        public MaskKey(char c3, String str, char c4) {
            this.key = c3;
            this.filter = str;
            this.placeholder = c4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final char getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final char getPlaceholder() {
            return this.placeholder;
        }
    }

    public BaseInputMask(MaskData initialMaskData) {
        Intrinsics.m151744j(initialMaskData, "initialMaskData");
        this.maskData = initialMaskData;
        this.filters = new LinkedHashMap();
        m120829z(this, initialMaskData, false, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m120824b(BaseInputMask baseInputMask, String str, Integer num, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyChangeFrom");
        }
        if ((i3 & 2) != 0) {
            num = null;
        }
        baseInputMask.mo120830a(str, num);
    }

    /* JADX INFO: renamed from: c */
    private final String m120825c(TextDiff textDiff, String newValue) {
        String strSubstring = newValue.substring(textDiff.getStart(), textDiff.getStart() + textDiff.getAdded());
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: d */
    private final String m120826d(TextDiff textDiff) {
        return m120835j(textDiff.getStart() + textDiff.getRemoved(), m120838m().size() - 1);
    }

    /* JADX INFO: renamed from: g */
    private final int m120827g(String string, int start) {
        int length;
        if (this.filters.size() <= 1) {
            int i3 = 0;
            while (start < m120838m().size()) {
                if (m120838m().get(start) instanceof MaskChar.Dynamic) {
                    i3++;
                }
                start++;
            }
            length = i3 - string.length();
        } else {
            String strM120832f = m120832f(string, start);
            int i4 = 0;
            while (i4 < m120838m().size() && Intrinsics.m151739e(strM120832f, m120832f(string, start + i4))) {
                i4++;
            }
            length = i4 - 1;
        }
        return RangesKt.m151903d(length, 0);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m120828v(BaseInputMask baseInputMask, String str, int i3, Integer num, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceChars");
        }
        if ((i4 & 4) != 0) {
            num = null;
        }
        baseInputMask.m120846u(str, i3, num);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m120829z(BaseInputMask baseInputMask, MaskData maskData, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMaskData");
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        baseInputMask.m120849y(maskData, z2);
    }

    /* JADX INFO: renamed from: a */
    public void mo120830a(String newValue, Integer position) {
        Intrinsics.m151744j(newValue, "newValue");
        TextDiff textDiffM120880a = TextDiff.INSTANCE.m120880a(m120842q(), newValue);
        if (position != null) {
            textDiffM120880a = new TextDiff(RangesKt.m151903d(position.intValue() - textDiffM120880a.getAdded(), 0), textDiffM120880a.getAdded(), textDiffM120880a.getRemoved());
        }
        m120831e(textDiffM120880a, m120845t(textDiffM120880a, newValue));
    }

    /* JADX INFO: renamed from: e */
    protected final void m120831e(TextDiff textDiff, int tailStart) {
        Intrinsics.m151744j(textDiff, "textDiff");
        int iM120839n = m120839n();
        if (textDiff.getStart() < iM120839n) {
            iM120839n = Math.min(m120836k(tailStart), m120842q().length());
        }
        this.cursorPosition = iM120839n;
    }

    /* JADX INFO: renamed from: f */
    protected final String m120832f(String substring, int start) {
        Intrinsics.m151744j(substring, "substring");
        StringBuilder sb = new StringBuilder();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f175967b = start;
        Function0<Regex> function0 = new Function0<Regex>() { // from class: com.yandex.div.core.util.mask.BaseInputMask$calculateInsertableSubstring$moveToAndGetNextHolderFilter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Regex invoke() {
                while (intRef.f175967b < this.m120838m().size() && !(this.m120838m().get(intRef.f175967b) instanceof BaseInputMask.MaskChar.Dynamic)) {
                    intRef.f175967b++;
                }
                Object objX0 = CollectionsKt.m151154x0(this.m120838m(), intRef.f175967b);
                BaseInputMask.MaskChar.Dynamic dynamic = objX0 instanceof BaseInputMask.MaskChar.Dynamic ? (BaseInputMask.MaskChar.Dynamic) objX0 : null;
                if (dynamic != null) {
                    return dynamic.getFilter();
                }
                return null;
            }
        };
        for (int i3 = 0; i3 < substring.length(); i3++) {
            char cCharAt = substring.charAt(i3);
            Regex regex = (Regex) function0.invoke();
            if (regex != null && regex.m157911i(String.valueOf(cCharAt))) {
                sb.append(cCharAt);
                intRef.f175967b++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "charsCanBeInsertedStringBuilder.toString()");
        return string;
    }

    /* JADX INFO: renamed from: h */
    protected final void m120833h(TextDiff textDiff) {
        Intrinsics.m151744j(textDiff, "textDiff");
        if (textDiff.getAdded() == 0 && textDiff.getRemoved() == 1) {
            for (int start = textDiff.getStart(); start >= 0; start--) {
                MaskChar maskChar = (MaskChar) m120838m().get(start);
                if (maskChar instanceof MaskChar.Dynamic) {
                    MaskChar.Dynamic dynamic = (MaskChar.Dynamic) maskChar;
                    if (dynamic.getChar() != null) {
                        dynamic.m120853d(null);
                        break;
                    }
                }
            }
        }
        m120834i(textDiff.getStart(), m120838m().size());
    }

    /* JADX INFO: renamed from: i */
    protected final void m120834i(int start, int end) {
        while (start < end && start < m120838m().size()) {
            MaskChar maskChar = (MaskChar) m120838m().get(start);
            if (maskChar instanceof MaskChar.Dynamic) {
                ((MaskChar.Dynamic) maskChar).m120853d(null);
            }
            start++;
        }
    }

    /* JADX INFO: renamed from: j */
    protected final String m120835j(int start, int end) {
        StringBuilder sb = new StringBuilder();
        while (start <= end) {
            MaskChar maskChar = (MaskChar) m120838m().get(start);
            if (maskChar instanceof MaskChar.Dynamic) {
                MaskChar.Dynamic dynamic = (MaskChar.Dynamic) maskChar;
                if (dynamic.getChar() != null) {
                    sb.append(dynamic.getChar());
                }
            }
            start++;
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "tailStringBuilder.toString()");
        return string;
    }

    /* JADX INFO: renamed from: k */
    protected final int m120836k(int start) {
        while (start < m120838m().size() && !(((MaskChar) m120838m().get(start)) instanceof MaskChar.Dynamic)) {
            start++;
        }
        return start;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getCursorPosition() {
        return this.cursorPosition;
    }

    /* JADX INFO: renamed from: m */
    protected final List m120838m() {
        List list = this.destructedValue;
        if (list != null) {
            return list;
        }
        Intrinsics.m151734B("destructedValue");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    protected final int m120839n() {
        int i3 = 0;
        for (MaskChar maskChar : m120838m()) {
            if ((maskChar instanceof MaskChar.Dynamic) && ((MaskChar.Dynamic) maskChar).getChar() == null) {
                if (i3 != -1) {
                    return i3;
                }
                return m120838m().size();
            }
            i3++;
        }
        i3 = -1;
        if (i3 != -1) {
            return i3;
        }
        return m120838m().size();
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    protected final MaskData getMaskData() {
        return this.maskData;
    }

    /* JADX INFO: renamed from: p */
    public final String m120841p() {
        return m120835j(0, m120838m().size() - 1);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e A[EDGE_INSN: B:20:0x005e->B:17:0x005e BREAK  A[LOOP:0: B:3:0x0014->B:16:0x005a], SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public final String m120842q() {
        StringBuilder sb = new StringBuilder();
        List listM120838m = m120838m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM120838m) {
            MaskChar maskChar = (MaskChar) obj;
            if (maskChar instanceof MaskChar.Static) {
                sb.append(((MaskChar.Static) maskChar).getChar());
            } else if (!(maskChar instanceof MaskChar.Dynamic)) {
                if (this.maskData.getAlwaysVisible()) {
                    break;
                    break;
                }
                Intrinsics.m151742h(maskChar, "null cannot be cast to non-null type com.yandex.div.core.util.mask.BaseInputMask.MaskChar.Dynamic");
                sb.append(((MaskChar.Dynamic) maskChar).getPlaceholder());
            } else {
                MaskChar.Dynamic dynamic = (MaskChar.Dynamic) maskChar;
                if (dynamic.getChar() == null) {
                    if (this.maskData.getAlwaysVisible()) {
                        break;
                    }
                    Intrinsics.m151742h(maskChar, "null cannot be cast to non-null type com.yandex.div.core.util.mask.BaseInputMask.MaskChar.Dynamic");
                    sb.append(((MaskChar.Dynamic) maskChar).getPlaceholder());
                } else {
                    sb.append(dynamic.getChar());
                }
            }
            arrayList.add(obj);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "stringBuilder.toString()");
        return string;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo120843r(Exception exception);

    /* JADX INFO: renamed from: s */
    public void mo120844s(String newRawValue) {
        Intrinsics.m151744j(newRawValue, "newRawValue");
        m120834i(0, m120838m().size());
        m120828v(this, newRawValue, 0, null, 4, null);
        this.cursorPosition = Math.min(this.cursorPosition, m120842q().length());
    }

    /* JADX INFO: renamed from: t */
    protected final int m120845t(TextDiff textDiff, String newValue) {
        Intrinsics.m151744j(textDiff, "textDiff");
        Intrinsics.m151744j(newValue, "newValue");
        String strM120825c = m120825c(textDiff, newValue);
        String strM120826d = m120826d(textDiff);
        m120833h(textDiff);
        int iM120839n = m120839n();
        m120846u(strM120825c, iM120839n, strM120826d.length() == 0 ? null : Integer.valueOf(m120827g(strM120826d, iM120839n)));
        int iM120839n2 = m120839n();
        m120828v(this, strM120826d, iM120839n2, null, 4, null);
        return iM120839n2;
    }

    /* JADX INFO: renamed from: u */
    protected final void m120846u(String substring, int start, Integer count) {
        Intrinsics.m151744j(substring, "substring");
        String strM120832f = m120832f(substring, start);
        if (count != null) {
            strM120832f = StringsKt.m158069E1(strM120832f, count.intValue());
        }
        int i3 = 0;
        while (start < m120838m().size() && i3 < strM120832f.length()) {
            MaskChar maskChar = (MaskChar) m120838m().get(start);
            char cCharAt = strM120832f.charAt(i3);
            if (maskChar instanceof MaskChar.Dynamic) {
                ((MaskChar.Dynamic) maskChar).m120853d(Character.valueOf(cCharAt));
                i3++;
            }
            start++;
        }
    }

    /* JADX INFO: renamed from: w */
    protected final void m120847w(int i3) {
        this.cursorPosition = i3;
    }

    /* JADX INFO: renamed from: x */
    protected final void m120848x(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.destructedValue = list;
    }

    /* JADX INFO: renamed from: y */
    public void m120849y(MaskData newMaskData, boolean restoreValue) {
        Object next;
        Intrinsics.m151744j(newMaskData, "newMaskData");
        String strM120841p = (Intrinsics.m151739e(this.maskData, newMaskData) || !restoreValue) ? null : m120841p();
        this.maskData = newMaskData;
        this.filters.clear();
        for (MaskKey maskKey : this.maskData.getDecoding()) {
            try {
                String filter = maskKey.getFilter();
                if (filter != null) {
                    this.filters.put(Character.valueOf(maskKey.getKey()), new Regex(filter));
                }
            } catch (PatternSyntaxException e3) {
                mo120843r(e3);
            }
        }
        String pattern = this.maskData.getPattern();
        ArrayList arrayList = new ArrayList(pattern.length());
        for (int i3 = 0; i3 < pattern.length(); i3++) {
            char cCharAt = pattern.charAt(i3);
            Iterator it = this.maskData.getDecoding().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((MaskKey) next).getKey() != cCharAt);
            MaskKey maskKey2 = (MaskKey) next;
            arrayList.add(maskKey2 != null ? new MaskChar.Dynamic(null, (Regex) this.filters.get(Character.valueOf(maskKey2.getKey())), maskKey2.getPlaceholder()) : new MaskChar.Static(cCharAt));
        }
        m120848x(arrayList);
        if (strM120841p != null) {
            mo120844s(strM120841p);
        }
    }
}
