package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class DefaultCompositeSequenceableLoaderFactory implements CompositeSequenceableLoaderFactory {
    @Override // com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory
    /* JADX INFO: renamed from: a */
    public SequenceableLoader mo70700a(SequenceableLoader... sequenceableLoaderArr) {
        return new CompositeSequenceableLoader(sequenceableLoaderArr);
    }
}
