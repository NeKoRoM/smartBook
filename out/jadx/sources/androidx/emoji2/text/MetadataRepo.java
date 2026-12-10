package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.AnyThread;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
@AnyThread
@RequiresApi
public final class MetadataRepo {

    /* JADX INFO: renamed from: a */
    private final MetadataList f37406a;

    /* JADX INFO: renamed from: b */
    private final char[] f37407b;

    /* JADX INFO: renamed from: c */
    private final Node f37408c = new Node(1024);

    /* JADX INFO: renamed from: d */
    private final Typeface f37409d;

    /* JADX INFO: loaded from: classes7.dex */
    @RestrictTo
    static class Node {

        /* JADX INFO: renamed from: a */
        private final SparseArray f37410a;

        /* JADX INFO: renamed from: b */
        private TypefaceEmojiRasterizer f37411b;

        private Node() {
            this(1);
        }

        Node(int i3) {
            this.f37410a = new SparseArray(i3);
        }

        /* JADX INFO: renamed from: a */
        Node m30515a(int i3) {
            SparseArray sparseArray = this.f37410a;
            if (sparseArray == null) {
                return null;
            }
            return (Node) sparseArray.get(i3);
        }

        /* JADX INFO: renamed from: b */
        final TypefaceEmojiRasterizer m30516b() {
            return this.f37411b;
        }

        /* JADX INFO: renamed from: c */
        void m30517c(TypefaceEmojiRasterizer typefaceEmojiRasterizer, int i3, int i4) {
            Node nodeM30515a = m30515a(typefaceEmojiRasterizer.m30532b(i3));
            if (nodeM30515a == null) {
                nodeM30515a = new Node();
                this.f37410a.put(typefaceEmojiRasterizer.m30532b(i3), nodeM30515a);
            }
            if (i4 > i3) {
                nodeM30515a.m30517c(typefaceEmojiRasterizer, i3 + 1, i4);
            } else {
                nodeM30515a.f37411b = typefaceEmojiRasterizer;
            }
        }
    }

    private MetadataRepo(Typeface typeface, MetadataList metadataList) {
        this.f37409d = typeface;
        this.f37406a = metadataList;
        this.f37407b = new char[metadataList.m30616l() * 2];
        m30507a(metadataList);
    }

    /* JADX INFO: renamed from: a */
    private void m30507a(MetadataList metadataList) {
        int iM30616l = metadataList.m30616l();
        for (int i3 = 0; i3 < iM30616l; i3++) {
            TypefaceEmojiRasterizer typefaceEmojiRasterizer = new TypefaceEmojiRasterizer(this, i3);
            Character.toChars(typefaceEmojiRasterizer.m30536f(), this.f37407b, i3 * 2);
            m30514h(typefaceEmojiRasterizer);
        }
    }

    /* JADX INFO: renamed from: b */
    public static MetadataRepo m30508b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            TraceCompat.m27476a("EmojiCompat.MetadataRepo.create");
            return new MetadataRepo(typeface, MetadataListReader.m30500b(byteBuffer));
        } finally {
            TraceCompat.m27477b();
        }
    }

    /* JADX INFO: renamed from: c */
    public char[] m30509c() {
        return this.f37407b;
    }

    /* JADX INFO: renamed from: d */
    public MetadataList m30510d() {
        return this.f37406a;
    }

    /* JADX INFO: renamed from: e */
    int m30511e() {
        return this.f37406a.m30617m();
    }

    /* JADX INFO: renamed from: f */
    Node m30512f() {
        return this.f37408c;
    }

    /* JADX INFO: renamed from: g */
    Typeface m30513g() {
        return this.f37409d;
    }

    /* JADX INFO: renamed from: h */
    void m30514h(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        Preconditions.m27671i(typefaceEmojiRasterizer, "emoji metadata cannot be null");
        Preconditions.m27664b(typefaceEmojiRasterizer.m30533c() > 0, "invalid metadata codepoint length");
        this.f37408c.m30517c(typefaceEmojiRasterizer, 0, typefaceEmojiRasterizer.m30533c() - 1);
    }
}
