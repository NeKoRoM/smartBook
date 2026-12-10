package com.google.android.material.color;

import android.content.Context;
import androidx.annotation.RequiresApi;
import com.google.android.material.R;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
class ResourcesLoaderColorResourcesOverride implements ColorResourcesOverride {

    /* JADX INFO: loaded from: classes8.dex */
    private static class ResourcesLoaderColorResourcesOverrideSingleton {

        /* JADX INFO: renamed from: a */
        private static final ResourcesLoaderColorResourcesOverride f82976a = new ResourcesLoaderColorResourcesOverride();
    }

    private ResourcesLoaderColorResourcesOverride() {
    }

    /* JADX INFO: renamed from: b */
    static ColorResourcesOverride m75913b() {
        return ResourcesLoaderColorResourcesOverrideSingleton.f82976a;
    }

    @Override // com.google.android.material.color.ColorResourcesOverride
    /* JADX INFO: renamed from: a */
    public boolean mo75847a(Context context, Map map) {
        if (!ResourcesLoaderUtils.m75915a(context, map)) {
            return false;
        }
        ThemeUtils.m75916a(context, R.style.f81594j);
        return true;
    }
}
