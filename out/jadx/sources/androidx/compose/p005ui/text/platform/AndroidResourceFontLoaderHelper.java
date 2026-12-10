package androidx.compose.p005ui.text.platform;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@RequiresApi
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/text/platform/AndroidResourceFontLoaderHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "resourceId", "Landroid/graphics/Typeface;", "a", "(Landroid/content/Context;I)Landroid/graphics/Typeface;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class AndroidResourceFontLoaderHelper {

    /* JADX INFO: renamed from: a */
    public static final AndroidResourceFontLoaderHelper f30470a = new AndroidResourceFontLoaderHelper();

    private AndroidResourceFontLoaderHelper() {
    }

    @DoNotInline
    @RequiresApi
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Typeface m23220a(@NotNull Context context, int resourceId) {
        return context.getResources().getFont(resourceId);
    }
}
