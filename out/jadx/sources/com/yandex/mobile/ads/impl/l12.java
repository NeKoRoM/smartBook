package com.yandex.mobile.ads.impl;

import android.webkit.URLUtil;
import java.net.URI;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class l12 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f154853a = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l12$a */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    public static final class C21965a {
        @JvmStatic
        /* JADX INFO: renamed from: a */
        public static boolean m138364a(@NotNull String url) {
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(url, "url");
            if (url.length() != 0) {
                String strM157914m = new Regex("http(s?)://").m157914m(url, "");
                for (EnumC21966b enumC21966b : EnumC21966b.values()) {
                    if (StringsKt.m157971R(strM157914m, enumC21966b.m138366a(), false, 2, null)) {
                        return false;
                    }
                }
            }
            return URLUtil.isNetworkUrl(url);
        }

        @JvmStatic
        /* JADX INFO: renamed from: b */
        public static boolean m138365b(@NotNull String url) {
            Intrinsics.m151744j(url, "url");
            if (url.length() == 0) {
                return false;
            }
            String strM157914m = new Regex("http(s?)://").m157914m(url, "");
            EnumC21966b.f154854c.getClass();
            EnumC21966b[] enumC21966bArr = {EnumC21966b.f154855d, EnumC21966b.f154856e, EnumC21966b.f154857f, EnumC21966b.f154858g};
            for (int i3 = 0; i3 < 4; i3++) {
                if (StringsKt.m157971R(strM157914m, enumC21966bArr[i3].m138366a(), false, 2, null)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 com.yandex.mobile.ads.impl.l12$b[], still in use, count: 1, list:
      (r3v6 com.yandex.mobile.ads.impl.l12$b[]) from 0x01ad: INVOKE (r3v6 com.yandex.mobile.ads.impl.l12$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l12$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class EnumC21966b {
        /* JADX INFO: Fake field, exist only in values array */
        EF0("sms:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF2("mailto:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF4("voicemail:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF5("tel:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF7("callto:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF9("fax:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF11("geo:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF13("map:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF14("maps:"),
        f154855d("market:"),
        f154856e("play:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF8("google.streetview:"),
        f154857f("market.android"),
        f154858g("play.google"),
        /* JADX INFO: Fake field, exist only in values array */
        EF168("map"),
        /* JADX INFO: Fake field, exist only in values array */
        EF181("maps"),
        /* JADX INFO: Fake field, exist only in values array */
        EF194("mobile.maps"),
        /* JADX INFO: Fake field, exist only in values array */
        EF207("m.maps"),
        /* JADX INFO: Fake field, exist only in values array */
        EF220("maps.yandex.ru"),
        /* JADX INFO: Fake field, exist only in values array */
        EF233("message:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF246("sip:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF259("skype:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF268("sms:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF281("gtalk:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF294("spotify:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF307("lastfm:"),
        /* JADX INFO: Fake field, exist only in values array */
        EF320("yastore:");


        /* JADX INFO: renamed from: c */
        @NotNull
        public static final a f154854c;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f154860b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l12$b$a */
        @SourceDebugExtension
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(int i3) {
                this();
            }
        }

        static {
            EnumEntriesKt.m151454a(enumC21966bArr);
            f154854c = new a(0);
        }

        private EnumC21966b(String str) {
            super(str, i);
            this.f154860b = str;
        }

        public static EnumC21966b valueOf(String str) {
            return (EnumC21966b) Enum.valueOf(EnumC21966b.class, str);
        }

        public static EnumC21966b[] values() {
            return (EnumC21966b[]) f154859h.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m138366a() {
            return this.f154860b;
        }
    }

    static {
        Pattern.compile("maps.yandex");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m138363a(@Nullable String str) {
        Object objM150685b;
        try {
            Result.Companion companion = Result.INSTANCE;
            new URI(str);
            objM150685b = Result.m150685b(Boolean.valueOf((str == null || str.length() == 0) ? false : true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m150690g(objM150685b)) {
            objM150685b = bool;
        }
        return ((Boolean) objM150685b).booleanValue();
    }
}
