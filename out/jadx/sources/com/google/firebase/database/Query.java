package com.google.firebase.database;

import com.google.firebase.database.core.ChildEventRegistration;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.ValueEventRegistration;
import com.google.firebase.database.core.ZombieEventManager;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.core.view.QuerySpec;

/* JADX INFO: loaded from: classes.dex */
public class Query {

    /* JADX INFO: renamed from: a */
    protected final Repo f90013a;

    /* JADX INFO: renamed from: b */
    protected final Path f90014b;

    /* JADX INFO: renamed from: c */
    protected final QueryParams f90015c = QueryParams.f90703i;

    /* JADX INFO: renamed from: d */
    private final boolean f90016d = false;

    /* JADX INFO: renamed from: com.google.firebase.database.Query$4 */
    /* JADX INFO: loaded from: classes10.dex */
    class RunnableC118864 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f90023b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Query f90024c;

        @Override // java.lang.Runnable
        public void run() {
            Query query = this.f90024c;
            query.f90013a.m84246R(query.m83738h(), this.f90023b);
        }
    }

    Query(Repo repo, Path path) {
        this.f90013a = repo;
        this.f90014b = path;
    }

    /* JADX INFO: renamed from: b */
    private void m83730b(final EventRegistration eventRegistration) {
        ZombieEventManager.m84450b().m84452c(eventRegistration);
        this.f90013a.m84257j0(new Runnable() { // from class: com.google.firebase.database.Query.3
            @Override // java.lang.Runnable
            public void run() {
                Query.this.f90013a.m84241E(eventRegistration);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private void m83731k(final EventRegistration eventRegistration) {
        ZombieEventManager.m84450b().m84453e(eventRegistration);
        this.f90013a.m84257j0(new Runnable() { // from class: com.google.firebase.database.Query.2
            @Override // java.lang.Runnable
            public void run() {
                Query.this.f90013a.m84254c0(eventRegistration);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public ChildEventListener m83732a(ChildEventListener childEventListener) {
        m83730b(new ChildEventRegistration(this.f90013a, childEventListener, m83738h()));
        return childEventListener;
    }

    /* JADX INFO: renamed from: c */
    public void m83733c(final ValueEventListener valueEventListener) {
        m83730b(new ValueEventRegistration(this.f90013a, new ValueEventListener() { // from class: com.google.firebase.database.Query.1
            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: a */
            public void mo83700a(DatabaseError databaseError) {
                valueEventListener.mo83700a(databaseError);
            }

            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: b */
            public void mo83701b(DataSnapshot dataSnapshot) {
                Query.this.m83740j(this);
                valueEventListener.mo83701b(dataSnapshot);
            }
        }, m83738h()));
    }

    /* JADX INFO: renamed from: d */
    public ValueEventListener m83734d(ValueEventListener valueEventListener) {
        m83730b(new ValueEventRegistration(this.f90013a, valueEventListener, m83738h()));
        return valueEventListener;
    }

    /* JADX INFO: renamed from: e */
    public Path m83735e() {
        return this.f90014b;
    }

    /* JADX INFO: renamed from: f */
    public DatabaseReference m83736f() {
        return new DatabaseReference(this.f90013a, m83735e());
    }

    /* JADX INFO: renamed from: g */
    public Repo m83737g() {
        return this.f90013a;
    }

    /* JADX INFO: renamed from: h */
    public QuerySpec m83738h() {
        return new QuerySpec(this.f90014b, this.f90015c);
    }

    /* JADX INFO: renamed from: i */
    public void m83739i(ChildEventListener childEventListener) {
        if (childEventListener == null) {
            throw new NullPointerException("listener must not be null");
        }
        m83731k(new ChildEventRegistration(this.f90013a, childEventListener, m83738h()));
    }

    /* JADX INFO: renamed from: j */
    public void m83740j(ValueEventListener valueEventListener) {
        if (valueEventListener == null) {
            throw new NullPointerException("listener must not be null");
        }
        m83731k(new ValueEventRegistration(this.f90013a, valueEventListener, m83738h()));
    }
}
