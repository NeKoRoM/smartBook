package com.yandex.div.core.state;

import androidx.collection.ArrayMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class DivViewState {

    /* JADX INFO: renamed from: a */
    private final long f132249a;

    /* JADX INFO: renamed from: b */
    private final Map f132250b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public interface BlockState {
    }

    DivViewState(long j3) {
        this(j3, new ArrayMap());
    }

    DivViewState(long j3, Map map) {
        this.f132249a = j3;
        this.f132250b = map;
    }

    /* JADX INFO: renamed from: a */
    public BlockState m120594a(String str) {
        return (BlockState) this.f132250b.get(str);
    }

    /* JADX INFO: renamed from: b */
    Map m120595b() {
        return this.f132250b;
    }

    /* JADX INFO: renamed from: c */
    public long m120596c() {
        return this.f132249a;
    }

    /* JADX INFO: renamed from: d */
    public void m120597d(String str, BlockState blockState) {
        this.f132250b.put(str, blockState);
    }
}
