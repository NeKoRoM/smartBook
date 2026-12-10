package com.google.firebase.database;

import com.google.android.gms.tasks.Task;
import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.ValidationPath;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.database.core.utilities.encoding.CustomClassMapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityUtilities;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DatabaseReference extends Query {

    /* JADX INFO: renamed from: com.google.firebase.database.DatabaseReference$2 */
    /* JADX INFO: loaded from: classes10.dex */
    class RunnableC118732 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Node f89968b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Pair f89969c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ DatabaseReference f89970d;

        @Override // java.lang.Runnable
        public void run() {
            DatabaseReference databaseReference = this.f89970d;
            databaseReference.f90013a.m84259o0(databaseReference.m83735e().m84188h(ChildKey.m84778h()), this.f89968b, (CompletionListener) this.f89969c.m84566b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.DatabaseReference$3 */
    /* JADX INFO: loaded from: classes13.dex */
    class RunnableC118743 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CompoundWrite f89971b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Pair f89972c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Map f89973d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ DatabaseReference f89974f;

        @Override // java.lang.Runnable
        public void run() {
            DatabaseReference databaseReference = this.f89974f;
            databaseReference.f90013a.m84261q0(databaseReference.m83735e(), this.f89971b, (CompletionListener) this.f89972c.m84566b(), this.f89973d);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.DatabaseReference$4 */
    class RunnableC118754 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Transaction.Handler f89975b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f89976c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ DatabaseReference f89977d;

        @Override // java.lang.Runnable
        public void run() {
            DatabaseReference databaseReference = this.f89977d;
            databaseReference.f90013a.m84260p0(databaseReference.m83735e(), this.f89975b, this.f89976c);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.DatabaseReference$5 */
    /* JADX INFO: loaded from: classes4.dex */
    class RunnableC118765 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f89978b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ DatabaseReference f89979c;

        @Override // java.lang.Runnable
        public void run() {
            this.f89979c.f90013a.m84258n0(this.f89978b);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface CompletionListener {
        /* JADX INFO: renamed from: a */
        void mo83707a(DatabaseError databaseError, DatabaseReference databaseReference);
    }

    DatabaseReference(Repo repo, Path path) {
        super(repo, path);
    }

    /* JADX INFO: renamed from: p */
    private Task m83702p(Object obj, Node node, CompletionListener completionListener) {
        Validation.m84602i(m83735e());
        ValidationPath.m84420g(m83735e(), obj);
        Object objM84612j = CustomClassMapper.m84612j(obj);
        Validation.m84601h(objM84612j);
        final Node nodeM84870b = NodeUtilities.m84870b(objM84612j, node);
        final Pair pairM84593l = Utilities.m84593l(completionListener);
        this.f90013a.m84257j0(new Runnable() { // from class: com.google.firebase.database.DatabaseReference.1
            @Override // java.lang.Runnable
            public void run() {
                DatabaseReference databaseReference = DatabaseReference.this;
                databaseReference.f90013a.m84259o0(databaseReference.m83735e(), nodeM84870b, (CompletionListener) pairM84593l.m84566b());
            }
        });
        return (Task) pairM84593l.m84565a();
    }

    public boolean equals(Object obj) {
        return (obj instanceof DatabaseReference) && toString().equals(obj.toString());
    }

    public int hashCode() {
        return toString().hashCode();
    }

    /* JADX INFO: renamed from: l */
    public DatabaseReference m83703l(String str) {
        if (str == null) {
            throw new NullPointerException("Can't pass null for argument 'pathString' in child()");
        }
        if (m83735e().isEmpty()) {
            Validation.m84599f(str);
        } else {
            Validation.m84598e(str);
        }
        return new DatabaseReference(this.f90013a, m83735e().m84187g(new Path(str)));
    }

    /* JADX INFO: renamed from: m */
    public String m83704m() {
        if (m83735e().isEmpty()) {
            return null;
        }
        return m83735e().m84191l().m84779b();
    }

    /* JADX INFO: renamed from: n */
    public DatabaseReference m83705n() {
        Path pathM84193p = m83735e().m84193p();
        if (pathM84193p != null) {
            return new DatabaseReference(this.f90013a, pathM84193p);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public Task m83706o(Object obj) {
        return m83702p(obj, PriorityUtilities.m84877c(this.f90014b, null), null);
    }

    public String toString() {
        DatabaseReference databaseReferenceM83705n = m83705n();
        if (databaseReferenceM83705n == null) {
            return this.f90013a.toString();
        }
        try {
            return databaseReferenceM83705n.toString() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + URLEncoder.encode(m83704m(), C16907C.UTF8_NAME).replace("+", "%20");
        } catch (UnsupportedEncodingException e3) {
            throw new DatabaseException("Failed to URLEncode key: " + m83704m(), e3);
        }
    }
}
