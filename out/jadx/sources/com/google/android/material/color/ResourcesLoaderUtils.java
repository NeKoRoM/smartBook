package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import androidx.annotation.RequiresApi;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class ResourcesLoaderUtils {
    /* JADX INFO: renamed from: a */
    static boolean m75915a(Context context, Map map) {
        ResourcesLoader resourcesLoaderM75846a = ColorResourcesLoaderCreator.m75846a(context, map);
        if (resourcesLoaderM75846a == null) {
            return false;
        }
        context.getResources().addLoaders(resourcesLoaderM75846a);
        return true;
    }
}
