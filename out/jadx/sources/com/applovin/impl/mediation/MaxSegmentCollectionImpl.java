package com.applovin.impl.mediation;

import com.applovin.mediation.MaxSegment;
import com.applovin.mediation.MaxSegmentCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class MaxSegmentCollectionImpl implements MaxSegmentCollection {

    /* JADX INFO: renamed from: a */
    private final List f56332a;

    /* JADX INFO: renamed from: b */
    private final Map f56333b;

    /* JADX INFO: loaded from: classes5.dex */
    public static class BuilderImpl implements MaxSegmentCollection.Builder {

        /* JADX INFO: renamed from: a */
        private final List f56334a = new ArrayList();

        @Override // com.applovin.mediation.MaxSegmentCollection.Builder
        public MaxSegmentCollection.Builder addSegment(MaxSegment maxSegment) {
            this.f56334a.add(maxSegment);
            return this;
        }

        @Override // com.applovin.mediation.MaxSegmentCollection.Builder
        public MaxSegmentCollection build() {
            return new MaxSegmentCollectionImpl(this);
        }
    }

    private MaxSegmentCollectionImpl(BuilderImpl builderImpl) {
        List<MaxSegment> list = builderImpl.f56334a;
        this.f56332a = list;
        this.f56333b = new HashMap();
        for (MaxSegment maxSegment : list) {
            this.f56333b.put("segment_" + maxSegment.getKey(), maxSegment.getValues());
        }
    }

    public Map<String, List<Integer>> getJsonData() {
        return this.f56333b;
    }

    @Override // com.applovin.mediation.MaxSegmentCollection
    public List<MaxSegment> getSegments() {
        return this.f56332a;
    }

    public String toString() {
        return "MaxSegmentColletionImpl{segments=" + this.f56332a + "}";
    }
}
