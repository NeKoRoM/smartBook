package com.json.mediationsdk.metadata;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class MetaData {

    /* JADX INFO: renamed from: a */
    private String f101786a;

    /* JADX INFO: renamed from: b */
    private List<String> f101787b;

    /* JADX INFO: renamed from: c */
    private List<MetaDataValueTypes> f101788c;

    /* JADX INFO: loaded from: classes5.dex */
    public enum MetaDataValueTypes {
        META_DATA_VALUE_STRING,
        META_DATA_VALUE_BOOLEAN,
        META_DATA_VALUE_INT,
        META_DATA_VALUE_LONG,
        META_DATA_VALUE_DOUBLE,
        META_DATA_VALUE_FLOAT
    }

    public MetaData(String str, List<String> list) {
        this.f101786a = str;
        this.f101787b = list;
        this.f101788c = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f101788c.add(MetaDataValueTypes.META_DATA_VALUE_STRING);
        }
    }

    public MetaData(String str, List<String> list, List<MetaDataValueTypes> list2) {
        this.f101786a = str;
        this.f101787b = list;
        this.f101788c = list2;
    }

    public String getMetaDataKey() {
        return this.f101786a;
    }

    public List<String> getMetaDataValue() {
        return this.f101787b;
    }

    public List<MetaDataValueTypes> getMetaDataValueType() {
        return this.f101788c;
    }
}
