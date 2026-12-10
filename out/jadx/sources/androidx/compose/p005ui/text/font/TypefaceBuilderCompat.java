package androidx.compose.p005ui.text.font;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.ParcelFileDescriptor;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.text.ExperimentalTextApi;
import androidx.compose.p005ui.unit.AndroidDensity_androidKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DensityKt;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0019\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/text/font/TypefaceBuilderCompat;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "Landroid/content/Context;", "context", "", "Landroid/graphics/fonts/FontVariationAxis;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)[Landroid/graphics/fonts/FontVariationAxis;", "Landroid/content/res/AssetManager;", "assetManager", "", "path", "variationSettings", "Landroid/graphics/Typeface;", "a", "(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;Landroidx/compose/ui/text/font/FontVariation$Settings;)Landroid/graphics/Typeface;", "Ljava/io/File;", C14170v8.h.f104164b, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Landroid/content/Context;Landroidx/compose/ui/text/font/FontVariation$Settings;)Landroid/graphics/Typeface;", "Landroid/os/ParcelFileDescriptor;", "fileDescriptor", "c", "(Landroid/os/ParcelFileDescriptor;Landroid/content/Context;Landroidx/compose/ui/text/font/FontVariation$Settings;)Landroid/graphics/Typeface;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class TypefaceBuilderCompat {

    /* JADX INFO: renamed from: a */
    public static final TypefaceBuilderCompat f30263a = new TypefaceBuilderCompat();

    private TypefaceBuilderCompat() {
    }

    /* JADX INFO: renamed from: d */
    private final FontVariationAxis[] m22908d(FontVariation.Settings settings, Context context) {
        Density densityM23546a;
        if (context != null) {
            densityM23546a = AndroidDensity_androidKt.m23506a(context);
        } else {
            if (settings.getNeedsDensity()) {
                throw new IllegalStateException("Required density, but not provided");
            }
            densityM23546a = DensityKt.m23546a(1.0f, 1.0f);
        }
        List settings2 = settings.getSettings();
        ArrayList arrayList = new ArrayList(settings2.size());
        int size = settings2.size();
        for (int i3 = 0; i3 < size; i3++) {
            FontVariation.Setting setting = (FontVariation.Setting) settings2.get(i3);
            AbstractC1824i.m22939a();
            arrayList.add(AbstractC1823h.m22938a(setting.getAxisName(), setting.mo22870b(densityM23546a)));
        }
        return (FontVariationAxis[]) arrayList.toArray(new FontVariationAxis[0]);
    }

    @ExperimentalTextApi
    @DoNotInline
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Typeface m22909a(@NotNull AssetManager assetManager, @NotNull String path, @Nullable Context context, @NotNull FontVariation.Settings variationSettings) {
        if (context == null) {
            return null;
        }
        return AbstractC1822g.m22937a(assetManager, path).setFontVariationSettings(m22908d(variationSettings, context)).build();
    }

    @ExperimentalTextApi
    @DoNotInline
    @Nullable
    /* JADX INFO: renamed from: b */
    public final Typeface m22910b(@NotNull File file, @Nullable Context context, @NotNull FontVariation.Settings variationSettings) {
        if (context == null) {
            return null;
        }
        return AbstractC1821f.m22936a(file).setFontVariationSettings(m22908d(variationSettings, context)).build();
    }

    @ExperimentalTextApi
    @DoNotInline
    @Nullable
    /* JADX INFO: renamed from: c */
    public final Typeface m22911c(@NotNull ParcelFileDescriptor fileDescriptor, @Nullable Context context, @NotNull FontVariation.Settings variationSettings) {
        if (context == null) {
            return null;
        }
        AbstractC1826k.m22941a();
        return AbstractC1825j.m22940a(fileDescriptor.getFileDescriptor()).setFontVariationSettings(m22908d(variationSettings, context)).build();
    }
}
