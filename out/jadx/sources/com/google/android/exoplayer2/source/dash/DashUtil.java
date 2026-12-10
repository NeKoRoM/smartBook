package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class DashUtil {
    /* JADX INFO: renamed from: a */
    public static DataSpec m71332a(Representation representation, String str, RangedUri rangedUri, int i3, Map map) {
        return new DataSpec.Builder().m73302i(rangedUri.m71471b(str)).m73301h(rangedUri.f77722a).m73300g(rangedUri.f77723b).m73299f(m71338g(representation, rangedUri)).m73295b(i3).m73298e(map).m73294a();
    }

    /* JADX INFO: renamed from: b */
    public static ChunkIndex m71333b(DataSource dataSource, int i3, Representation representation) {
        return m71334c(dataSource, i3, representation, 0);
    }

    /* JADX INFO: renamed from: c */
    public static ChunkIndex m71334c(DataSource dataSource, int i3, Representation representation, int i4) {
        if (representation.m71477m() == null) {
            return null;
        }
        ChunkExtractor chunkExtractorM71337f = m71337f(i3, representation.f77727b);
        try {
            m71335d(chunkExtractorM71337f, dataSource, representation, i4, true);
            return chunkExtractorM71337f.mo71175c();
        } finally {
            chunkExtractorM71337f.release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private static void m71335d(ChunkExtractor chunkExtractor, DataSource dataSource, Representation representation, int i3, boolean z2) {
        RangedUri rangedUri = (RangedUri) Assertions.m73586e(representation.m71477m());
        if (z2) {
            RangedUri rangedUriMo71476l = representation.mo71476l();
            if (rangedUriMo71476l == null) {
                return;
            }
            RangedUri rangedUriM71470a = rangedUri.m71470a(rangedUriMo71476l, ((BaseUrl) representation.f77728c.get(i3)).f77673a);
            if (rangedUriM71470a == null) {
                m71336e(dataSource, representation, i3, chunkExtractor, rangedUri);
                rangedUri = rangedUriMo71476l;
            } else {
                rangedUri = rangedUriM71470a;
            }
        }
        m71336e(dataSource, representation, i3, chunkExtractor, rangedUri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private static void m71336e(DataSource dataSource, Representation representation, int i3, ChunkExtractor chunkExtractor, RangedUri rangedUri) {
        new InitializationChunk(dataSource, m71332a(representation, ((BaseUrl) representation.f77728c.get(i3)).f77673a, rangedUri, 0, ImmutableMap.m80234p()), representation.f77727b, 0, null, chunkExtractor).load();
    }

    /* JADX INFO: renamed from: f */
    private static ChunkExtractor m71337f(int i3, Format format) {
        String str = format.f73596m;
        return new BundledChunkExtractor((str == null || !(str.startsWith("video/webm") || str.startsWith(MimeTypes.AUDIO_WEBM))) ? new FragmentedMp4Extractor() : new MatroskaExtractor(), i3, format);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static String m71338g(Representation representation, RangedUri rangedUri) {
        String strMo71474j = representation.mo71474j();
        return strMo71474j != null ? strMo71474j : rangedUri.m71471b(((BaseUrl) representation.f77728c.get(0)).f77673a).toString();
    }
}
