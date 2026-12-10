package androidx.core.view;

import android.view.Menu;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Landroid/view/Menu;", "", "Landroid/view/MenuItem;", "a", "(Landroid/view/Menu;)Ljava/util/Iterator;", "core-ktx_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MenuKt {
    /* JADX INFO: renamed from: a */
    public static final Iterator m27798a(Menu menu) {
        return new MenuKt$iterator$1(menu);
    }
}
