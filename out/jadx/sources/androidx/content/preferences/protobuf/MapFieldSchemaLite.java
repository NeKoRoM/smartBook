package androidx.content.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class MapFieldSchemaLite implements MapFieldSchema {
    MapFieldSchemaLite() {
    }

    /* JADX INFO: renamed from: a */
    private static int m29850a(int i3, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapEntryLite mapEntryLite = (MapEntryLite) obj2;
        int iM29837a = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            iM29837a += mapEntryLite.m29837a(i3, entry.getKey(), entry.getValue());
        }
        return iM29837a;
    }

    /* JADX INFO: renamed from: b */
    private static MapFieldLite m29851b(Object obj, Object obj2) {
        MapFieldLite mapFieldLiteM29849r = (MapFieldLite) obj;
        MapFieldLite mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteM29849r.m29846o()) {
                mapFieldLiteM29849r = mapFieldLiteM29849r.m29849r();
            }
            mapFieldLiteM29849r.m29848q(mapFieldLite);
        }
        return mapFieldLiteM29849r;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public Map forMapData(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public MapEntryLite.Metadata forMapMetadata(Object obj) {
        return ((MapEntryLite) obj).m29838c();
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public Map forMutableMapData(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public int getSerializedSize(int i3, Object obj, Object obj2) {
        return m29850a(i3, obj, obj2);
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public boolean isImmutable(Object obj) {
        return !((MapFieldLite) obj).m29846o();
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public Object mergeFrom(Object obj, Object obj2) {
        return m29851b(obj, obj2);
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public Object newMapField(Object obj) {
        return MapFieldLite.m29842d().m29849r();
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public Object toImmutable(Object obj) {
        ((MapFieldLite) obj).m29847p();
        return obj;
    }
}
