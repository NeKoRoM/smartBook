package com.kursx.smartbook.shared;

import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\tj\u0002\b\fj\u0002\b\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Product;", "", "<init>", "(Ljava/lang/String;I)V", "Lcom/kursx/smartbook/prefs/KeyValue;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/prefs/KeyValue;", "e", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "c", "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "s", "t", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public enum Product {
    PREMIUM { // from class: com.kursx.smartbook.shared.Product.PREMIUM
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104905e();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(InterfaceC13347c3.d.b.f99519j, IronSourceConstants.FIRST_INSTANCE_RESULT, 101, InterfaceC13347c3.d.b.f99516g, 105, 117, InterfaceC13347c3.d.b.f99516g);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            return EncrDataImpl.INSTANCE.m108271a(80, 80, 82, 69, 77, 73, 85, 77, 10);
        }
    },
    REWORD_PREMIUM { // from class: com.kursx.smartbook.shared.Product.REWORD_PREMIUM
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104907g();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(IronSourceConstants.FIRST_INSTANCE_RESULT, 101, 119, InterfaceC13347c3.d.b.f99518i, IronSourceConstants.FIRST_INSTANCE_RESULT, 100, 95, InterfaceC13347c3.d.b.f99519j, IronSourceConstants.FIRST_INSTANCE_RESULT, 101, InterfaceC13347c3.d.b.f99516g, 105, 117, InterfaceC13347c3.d.b.f99516g);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            return EncrDataImpl.INSTANCE.m108271a(80, 80, 82, 69, 77, 73, 85, 77, 10);
        }
    },
    REVERSO { // from class: com.kursx.smartbook.shared.Product.REVERSO
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return new KeyValue(SBKey.REVERSO_COST.f112660c, "$1.00");
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(IronSourceConstants.FIRST_INSTANCE_RESULT, 101, 118, 101, IronSourceConstants.FIRST_INSTANCE_RESULT, io.appmetrica.analytics.BuildConfig.API_LEVEL, InterfaceC13347c3.d.b.f99518i);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    OXFORD { // from class: com.kursx.smartbook.shared.Product.OXFORD
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return new KeyValue(SBKey.OXFORD_COST.f112639c, "$1.00");
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(InterfaceC13347c3.d.b.f99518i, 120, 102, InterfaceC13347c3.d.b.f99518i, IronSourceConstants.FIRST_INSTANCE_RESULT, 100);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    PREMIUM_BOOKS { // from class: com.kursx.smartbook.shared.Product.PREMIUM_BOOKS
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return new KeyValue(SBKey.PREMIUM_BOOKS_COST.f112643c, "$2.00");
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(InterfaceC13347c3.d.b.f99519j, IronSourceConstants.FIRST_INSTANCE_RESULT, 101, InterfaceC13347c3.d.b.f99516g, 105, 117, InterfaceC13347c3.d.b.f99516g, 95, 98, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99518i, 107, io.appmetrica.analytics.BuildConfig.API_LEVEL);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    SUBSCRIPTION { // from class: com.kursx.smartbook.shared.Product.SUBSCRIPTION
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104923w();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(io.appmetrica.analytics.BuildConfig.API_LEVEL, 117, 98, io.appmetrica.analytics.BuildConfig.API_LEVEL, 99, IronSourceConstants.FIRST_INSTANCE_RESULT, 105, InterfaceC13347c3.d.b.f99519j, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            return EncrDataImpl.INSTANCE.m108271a(83, 83, 85, 66, 83, 67, 82, 73, 80, 84, 73, 79, 78);
        }
    },
    HALF_YEAR_SUBSCRIPTION { // from class: com.kursx.smartbook.shared.Product.HALF_YEAR_SUBSCRIPTION
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104925y();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(104, 97, 108, 102, 95, 121, 101, 97, IronSourceConstants.FIRST_INSTANCE_RESULT, 95, io.appmetrica.analytics.BuildConfig.API_LEVEL, 117, 98, io.appmetrica.analytics.BuildConfig.API_LEVEL, 99, IronSourceConstants.FIRST_INSTANCE_RESULT, 105, InterfaceC13347c3.d.b.f99519j, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    YEAR_SUBSCRIPTION { // from class: com.kursx.smartbook.shared.Product.YEAR_SUBSCRIPTION
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104925y();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(121, 101, 97, IronSourceConstants.FIRST_INSTANCE_RESULT, 95, io.appmetrica.analytics.BuildConfig.API_LEVEL, 117, 98, io.appmetrica.analytics.BuildConfig.API_LEVEL, 99, IronSourceConstants.FIRST_INSTANCE_RESULT, 105, InterfaceC13347c3.d.b.f99519j, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    YEAR_SUBSCRIPTION_1 { // from class: com.kursx.smartbook.shared.Product.YEAR_SUBSCRIPTION_1
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104925y();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(121, 101, 97, IronSourceConstants.FIRST_INSTANCE_RESULT, 95, io.appmetrica.analytics.BuildConfig.API_LEVEL, 117, 98, io.appmetrica.analytics.BuildConfig.API_LEVEL, 99, IronSourceConstants.FIRST_INSTANCE_RESULT, 105, InterfaceC13347c3.d.b.f99519j, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h) + "_1";
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    RECOMMENDATIONS { // from class: com.kursx.smartbook.shared.Product.RECOMMENDATIONS
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return new KeyValue(SBKey.RECOMMENDATIONS_COST.f112656c, "$1.00");
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(IronSourceConstants.FIRST_INSTANCE_RESULT, 101, 99, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99516g, InterfaceC13347c3.d.b.f99516g, 101, InterfaceC13347c3.d.b.f99517h, 100, 97, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h, io.appmetrica.analytics.BuildConfig.API_LEVEL);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    ADS { // from class: com.kursx.smartbook.shared.Product.ADS
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return new KeyValue(SBKey.ADS_COST.f112566c, "$2.00");
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(100, 105, io.appmetrica.analytics.BuildConfig.API_LEVEL, 97, 98, 108, 101, 95, 97, 100, io.appmetrica.analytics.BuildConfig.API_LEVEL);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    OFFLINE { // from class: com.kursx.smartbook.shared.Product.OFFLINE
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104923w();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(InterfaceC13347c3.d.b.f99518i, 102, 102, 108, 105, InterfaceC13347c3.d.b.f99517h, 101);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    EXPORT { // from class: com.kursx.smartbook.shared.Product.EXPORT
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104923w();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(101, 120, InterfaceC13347c3.d.b.f99519j, InterfaceC13347c3.d.b.f99518i, IronSourceConstants.FIRST_INSTANCE_RESULT, 116);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    TRANSLATION { // from class: com.kursx.smartbook.shared.Product.TRANSLATION
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104923w();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(116, IronSourceConstants.FIRST_INSTANCE_RESULT, 97, InterfaceC13347c3.d.b.f99517h, io.appmetrica.analytics.BuildConfig.API_LEVEL, 108, 97, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    WORDS_STATISTICS { // from class: com.kursx.smartbook.shared.Product.WORDS_STATISTICS
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104923w();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(119, InterfaceC13347c3.d.b.f99518i, IronSourceConstants.FIRST_INSTANCE_RESULT, 100, io.appmetrica.analytics.BuildConfig.API_LEVEL, 95, io.appmetrica.analytics.BuildConfig.API_LEVEL, 116, 97, 116, 105, io.appmetrica.analytics.BuildConfig.API_LEVEL, 116, 105, 99, io.appmetrica.analytics.BuildConfig.API_LEVEL);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    GOOGLE_TRANSLATION { // from class: com.kursx.smartbook.shared.Product.GOOGLE_TRANSLATION
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104923w();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(InterfaceC13347c3.d.b.f99513d, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99513d, 108, 101, 95, 116, IronSourceConstants.FIRST_INSTANCE_RESULT, 97, InterfaceC13347c3.d.b.f99517h, io.appmetrica.analytics.BuildConfig.API_LEVEL, 108, 97, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    },
    DONATION { // from class: com.kursx.smartbook.shared.Product.DONATION
        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: b */
        public KeyValue mo108385b() {
            return KeyValue.INSTANCE.m104902b();
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: d */
        public String mo108386d() {
            return EncrDataImpl.INSTANCE.m108271a(100, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h, 97, 116, 105, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99517h);
        }

        @Override // com.kursx.smartbook.shared.Product
        /* JADX INFO: renamed from: e */
        public String mo108387e() {
            String strMo108386d = mo108386d();
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = strMo108386d.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    };


    /* JADX INFO: renamed from: v */
    private static final /* synthetic */ EnumEntries f117392v = EnumEntriesKt.m151454a(m108383a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Product$Companion;", "", "<init>", "()V", "", "Lcom/kursx/smartbook/shared/Product;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Set;", "", "c", "()Ljava/util/List;", "a", "", "AUTO_TRANSLATION", "Ljava/lang/String;", "AUTO_PRONUNCIATION", "OFFLINE_PARAGRAPHS", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m108388a() {
            return CollectionsKt.m151102P0(Product.m108384c(), m108389b());
        }

        /* JADX INFO: renamed from: b */
        public final Set m108389b() {
            return SetsKt.m151246i(Product.SUBSCRIPTION, Product.HALF_YEAR_SUBSCRIPTION, Product.YEAR_SUBSCRIPTION, Product.YEAR_SUBSCRIPTION_1);
        }

        /* JADX INFO: renamed from: c */
        public final List m108390c() {
            Set setM108389b = Product.INSTANCE.m108389b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setM108389b) {
                if (ProductKt.m108393c((Product) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
    }

    /* synthetic */ Product(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public static EnumEntries m108384c() {
        return f117392v;
    }

    /* JADX INFO: renamed from: b */
    public abstract KeyValue mo108385b();

    /* JADX INFO: renamed from: d */
    public abstract String mo108386d();

    /* JADX INFO: renamed from: e */
    public abstract String mo108387e();
}
