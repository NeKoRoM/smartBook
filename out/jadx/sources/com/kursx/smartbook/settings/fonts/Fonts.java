package com.kursx.smartbook.settings.fonts;

import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\r¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/settings/fonts/Fonts;", "Lcom/kursx/smartbook/shared/IFonts;", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "language", "e", "(Ljava/lang/String;)Ljava/lang/String;", "f", "()Ljava/lang/String;", "Landroid/graphics/Typeface;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroid/graphics/Typeface;", "c", "()Landroid/graphics/Typeface;", "a", C14170v8.h.f104159W, "g", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "advancedPreferences", "bionicRegularDefaultKey", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Fonts implements IFonts {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AdvancedPreferences advancedPreferences;

    public Fonts(DirectoriesManager directoriesManager, Preferences prefs) {
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(prefs, "prefs");
        this.directoriesManager = directoriesManager;
        this.prefs = prefs;
        this.advancedPreferences = new AdvancedPreferences(prefs, null);
    }

    /* JADX INFO: renamed from: d */
    private final String m107255d() {
        return this.advancedPreferences.m104862f() ? "Bionic Regular" : "Droidserif Regular";
    }

    @Override // com.kursx.smartbook.shared.IFonts
    /* JADX INFO: renamed from: a */
    public Typeface mo107256a() {
        return m107261g(this.prefs.m104947h(SBKey.SETTINGS_BIONIC_TYPEFACE.f112679c, "Bionic Bold"));
    }

    @Override // com.kursx.smartbook.shared.IFonts
    /* JADX INFO: renamed from: b */
    public Typeface mo107257b(String language) {
        Intrinsics.m151744j(language, "language");
        return m107261g(m107259e(language));
    }

    @Override // com.kursx.smartbook.shared.IFonts
    /* JADX INFO: renamed from: c */
    public Typeface mo107258c() {
        return m107261g(m107260f());
    }

    /* JADX INFO: renamed from: e */
    public final String m107259e(String language) {
        Intrinsics.m151744j(language, "language");
        return (Intrinsics.m151739e(language, "zh") || Intrinsics.m151739e(language, "zhtw")) ? Preferences.m104927l(this.prefs, SBKey.SETTINGS_ZH_TYPEFACE.f112715c, null, 2, null) : this.prefs.m104947h(SBKey.SETTINGS_TYPEFACE.f112711c, m107255d());
    }

    /* JADX INFO: renamed from: f */
    public final String m107260f() {
        return this.prefs.m104947h(SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c, m107255d());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:38:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0038, please report this as an issue */
    /* JADX INFO: renamed from: g */
    public Typeface m107261g(String key) {
        File file;
        Typeface typefaceCreateFromFile = null;
        if (key != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1431958525) {
                if (iHashCode != -105227567) {
                    if (iHashCode == 109326717 && key.equals(C16907C.SERIF_NAME)) {
                        typefaceCreateFromFile = Typeface.SERIF;
                    } else {
                        file = new File(this.directoriesManager.getFontsDir(), key + ".ttf");
                        if (file.exists()) {
                            try {
                                typefaceCreateFromFile = Typeface.createFromFile(file);
                            } catch (IndexOutOfBoundsException e3) {
                                if (file.length() > 0) {
                                    LoggerKt.m108355b(e3, key + " " + file.length());
                                }
                                file.delete();
                            } catch (OutOfMemoryError e4) {
                                e4.printStackTrace();
                            } catch (RuntimeException e5) {
                                file.delete();
                                LoggerKt.m108355b(e5, key);
                            }
                        }
                    }
                } else if (key.equals("sans_serif")) {
                    typefaceCreateFromFile = Typeface.SANS_SERIF;
                } else {
                    file = new File(this.directoriesManager.getFontsDir(), key + ".ttf");
                    if (file.exists()) {
                        typefaceCreateFromFile = Typeface.createFromFile(file);
                    }
                }
            } else if (key.equals("monospace")) {
                typefaceCreateFromFile = Typeface.MONOSPACE;
            } else {
                file = new File(this.directoriesManager.getFontsDir(), key + ".ttf");
                if (file.exists()) {
                    typefaceCreateFromFile = Typeface.createFromFile(file);
                }
            }
        }
        if (typefaceCreateFromFile != null) {
            return typefaceCreateFromFile;
        }
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.m151743i(DEFAULT, "DEFAULT");
        return DEFAULT;
    }
}
