package com.google.android.material.color;

import androidx.annotation.RestrictTo;
import com.google.android.material.R;
import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public final class MaterialColorUtilitiesHelper {

    /* JADX INFO: renamed from: a */
    private static final MaterialDynamicColors f82974a;

    /* JADX INFO: renamed from: b */
    private static final Map f82975b;

    static {
        MaterialDynamicColors materialDynamicColors = new MaterialDynamicColors();
        f82974a = materialDynamicColors;
        HashMap map = new HashMap();
        map.put(Integer.valueOf(R.color.f81250A), materialDynamicColors.m76207B3());
        map.put(Integer.valueOf(R.color.f81292p), materialDynamicColors.m76240q3());
        map.put(Integer.valueOf(R.color.f81252C), materialDynamicColors.m76235j1());
        map.put(Integer.valueOf(R.color.f81251B), materialDynamicColors.m76208C3());
        map.put(Integer.valueOf(R.color.f81293q), materialDynamicColors.m76241r3());
        map.put(Integer.valueOf(R.color.f81253D), materialDynamicColors.m76209D3());
        map.put(Integer.valueOf(R.color.f81294r), materialDynamicColors.m76242s3());
        map.put(Integer.valueOf(R.color.f81254E), materialDynamicColors.m76210E3());
        map.put(Integer.valueOf(R.color.f81295s), materialDynamicColors.m76243t3());
        map.put(Integer.valueOf(R.color.f81265P), materialDynamicColors.m76220O3());
        map.put(Integer.valueOf(R.color.f81299w), materialDynamicColors.m76246w3());
        map.put(Integer.valueOf(R.color.f81266Q), materialDynamicColors.m76221P3());
        map.put(Integer.valueOf(R.color.f81300x), materialDynamicColors.m76247x3());
        map.put(Integer.valueOf(R.color.f81283g), materialDynamicColors.m76227a1());
        map.put(Integer.valueOf(R.color.f81289m), materialDynamicColors.m76237n3());
        map.put(Integer.valueOf(R.color.f81255F), materialDynamicColors.m76211F3());
        map.put(Integer.valueOf(R.color.f81296t), materialDynamicColors.m76244u3());
        map.put(Integer.valueOf(R.color.f81264O), materialDynamicColors.m76219N3());
        map.put(Integer.valueOf(R.color.f81298v), materialDynamicColors.m76245v3());
        map.put(Integer.valueOf(R.color.f81263N), materialDynamicColors.m76236k1());
        map.put(Integer.valueOf(R.color.f81297u), materialDynamicColors.m76234i1());
        map.put(Integer.valueOf(R.color.f81256G), materialDynamicColors.m76212G3());
        map.put(Integer.valueOf(R.color.f81262M), materialDynamicColors.m76218M3());
        map.put(Integer.valueOf(R.color.f81257H), materialDynamicColors.m76213H3());
        map.put(Integer.valueOf(R.color.f81260K), materialDynamicColors.m76216K3());
        map.put(Integer.valueOf(R.color.f81258I), materialDynamicColors.m76214I3());
        map.put(Integer.valueOf(R.color.f81261L), materialDynamicColors.m76217L3());
        map.put(Integer.valueOf(R.color.f81259J), materialDynamicColors.m76215J3());
        map.put(Integer.valueOf(R.color.f81301y), materialDynamicColors.m76248y3());
        map.put(Integer.valueOf(R.color.f81302z), materialDynamicColors.m76249z3());
        map.put(Integer.valueOf(R.color.f81287k), materialDynamicColors.m76231e1());
        map.put(Integer.valueOf(R.color.f81290n), materialDynamicColors.m76238o3());
        map.put(Integer.valueOf(R.color.f81288l), materialDynamicColors.m76232f1());
        map.put(Integer.valueOf(R.color.f81291o), materialDynamicColors.m76239p3());
        map.put(Integer.valueOf(R.color.f81284h), materialDynamicColors.m76228b1());
        map.put(Integer.valueOf(R.color.f81286j), materialDynamicColors.m76230d1());
        map.put(Integer.valueOf(R.color.f81285i), materialDynamicColors.m76229c1());
        map.put(Integer.valueOf(R.color.f81268S), materialDynamicColors.m76223R3());
        map.put(Integer.valueOf(R.color.f81270U), materialDynamicColors.m76225T3());
        map.put(Integer.valueOf(R.color.f81271V), materialDynamicColors.m76226U3());
        map.put(Integer.valueOf(R.color.f81269T), materialDynamicColors.m76224S3());
        map.put(Integer.valueOf(R.color.f81267R), materialDynamicColors.m76222Q3());
        f82975b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public static Map m75897a(DynamicScheme dynamicScheme) {
        HashMap map = new HashMap();
        for (Map.Entry entry : f82975b.entrySet()) {
            map.put((Integer) entry.getKey(), Integer.valueOf(((DynamicColor) entry.getValue()).m75965d(dynamicScheme)));
        }
        return Collections.unmodifiableMap(map);
    }
}
