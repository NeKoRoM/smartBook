package com.google.android.exoplayer2.p198ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class DefaultTrackNameProvider implements TrackNameProvider {

    /* JADX INFO: renamed from: a */
    private final Resources f79554a;

    public DefaultTrackNameProvider(Resources resources) {
        this.f79554a = (Resources) Assertions.m73586e(resources);
    }

    /* JADX INFO: renamed from: b */
    private String m72883b(Format format) {
        int i3 = format.f73576A;
        if (i3 == -1 || i3 < 1) {
            return "";
        }
        if (i3 == 1) {
            return this.f79554a.getString(R.string.f79676g);
        }
        if (i3 == 2) {
            return this.f79554a.getString(R.string.f79684o);
        }
        if (i3 == 6 || i3 == 7) {
            return this.f79554a.getString(R.string.f79686q);
        }
        return i3 != 8 ? this.f79554a.getString(R.string.f79685p) : this.f79554a.getString(R.string.f79687r);
    }

    /* JADX INFO: renamed from: c */
    private String m72884c(Format format) {
        int i3 = format.f73593j;
        return i3 == -1 ? "" : this.f79554a.getString(R.string.f79675f, Float.valueOf(i3 / 1000000.0f));
    }

    /* JADX INFO: renamed from: d */
    private String m72885d(Format format) {
        return TextUtils.isEmpty(format.f73587c) ? "" : format.f73587c;
    }

    /* JADX INFO: renamed from: e */
    private String m72886e(Format format) {
        String strM72891j = m72891j(m72887f(format), m72889h(format));
        return TextUtils.isEmpty(strM72891j) ? m72885d(format) : strM72891j;
    }

    /* JADX INFO: renamed from: f */
    private String m72887f(Format format) {
        String str = format.f73588d;
        if (TextUtils.isEmpty(str) || C16907C.LANGUAGE_UNDETERMINED.equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Util.f80617a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeM73985O = Util.m73985O();
        String displayName = localeForLanguageTag.getDisplayName(localeM73985O);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeM73985O) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    /* JADX INFO: renamed from: g */
    private String m72888g(Format format) {
        int i3 = format.f73602s;
        int i4 = format.f73603t;
        return (i3 == -1 || i4 == -1) ? "" : this.f79554a.getString(R.string.f79677h, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    /* JADX INFO: renamed from: h */
    private String m72889h(Format format) {
        String string = (format.f73590g & 2) != 0 ? this.f79554a.getString(R.string.f79678i) : "";
        if ((format.f73590g & 4) != 0) {
            string = m72891j(string, this.f79554a.getString(R.string.f79681l));
        }
        if ((format.f73590g & 8) != 0) {
            string = m72891j(string, this.f79554a.getString(R.string.f79680k));
        }
        return (format.f73590g & 1088) != 0 ? m72891j(string, this.f79554a.getString(R.string.f79679j)) : string;
    }

    /* JADX INFO: renamed from: i */
    private static int m72890i(Format format) {
        int iM73774k = MimeTypes.m73774k(format.f73597n);
        if (iM73774k != -1) {
            return iM73774k;
        }
        if (MimeTypes.m73777n(format.f73594k) != null) {
            return 2;
        }
        if (MimeTypes.m73766c(format.f73594k) != null) {
            return 1;
        }
        if (format.f73602s == -1 && format.f73603t == -1) {
            return (format.f73576A == -1 && format.f73577B == -1) ? -1 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: j */
    private String m72891j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f79554a.getString(R.string.f79674e, string, str);
            }
        }
        return string;
    }

    @Override // com.google.android.exoplayer2.p198ui.TrackNameProvider
    /* JADX INFO: renamed from: a */
    public String mo72892a(Format format) {
        String strM72891j;
        int iM72890i = m72890i(format);
        if (iM72890i == 2) {
            strM72891j = m72891j(m72889h(format), m72888g(format), m72884c(format));
        } else {
            strM72891j = iM72890i == 1 ? m72891j(m72886e(format), m72883b(format), m72884c(format)) : m72886e(format);
        }
        return strM72891j.length() == 0 ? this.f79554a.getString(R.string.f79688s) : strM72891j;
    }
}
