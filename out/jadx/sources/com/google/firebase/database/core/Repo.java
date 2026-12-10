package com.google.firebase.database.core;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.Query;
import com.google.firebase.database.Transaction;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.ListenHashProvider;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.connection.RequestResultCallback;
import com.google.firebase.database.core.persistence.NoopPersistenceManager;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.DefaultClock;
import com.google.firebase.database.core.utilities.DefaultRunLoop;
import com.google.firebase.database.core.utilities.OffsetClock;
import com.google.firebase.database.core.utilities.Tree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.EventRaiser;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.RangeMerge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class Repo implements PersistentConnection.Delegate {

    /* JADX INFO: renamed from: a */
    private final RepoInfo f90332a;

    /* JADX INFO: renamed from: c */
    private PersistentConnection f90334c;

    /* JADX INFO: renamed from: d */
    private SnapshotHolder f90335d;

    /* JADX INFO: renamed from: e */
    private SparseSnapshotTree f90336e;

    /* JADX INFO: renamed from: f */
    private Tree f90337f;

    /* JADX INFO: renamed from: h */
    private final EventRaiser f90339h;

    /* JADX INFO: renamed from: i */
    private final Context f90340i;

    /* JADX INFO: renamed from: j */
    private final LogWrapper f90341j;

    /* JADX INFO: renamed from: k */
    private final LogWrapper f90342k;

    /* JADX INFO: renamed from: l */
    private final LogWrapper f90343l;

    /* JADX INFO: renamed from: o */
    private SyncTree f90346o;

    /* JADX INFO: renamed from: p */
    private SyncTree f90347p;

    /* JADX INFO: renamed from: q */
    private FirebaseDatabase f90348q;

    /* JADX INFO: renamed from: b */
    private final OffsetClock f90333b = new OffsetClock(new DefaultClock(), 0);

    /* JADX INFO: renamed from: g */
    private boolean f90338g = false;

    /* JADX INFO: renamed from: m */
    public long f90344m = 0;

    /* JADX INFO: renamed from: n */
    private long f90345n = 1;

    /* JADX INFO: renamed from: r */
    private boolean f90349r = false;

    /* JADX INFO: renamed from: s */
    private long f90350s = 0;

    /* JADX INFO: renamed from: com.google.firebase.database.core.Repo$9 */
    /* JADX INFO: loaded from: classes10.dex */
    class RunnableC119619 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Query f90418b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TaskCompletionSource f90419c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Repo f90420d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Repo f90421f;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m84271d(TaskCompletionSource taskCompletionSource, DataSnapshot dataSnapshot, Query query, Repo repo, Task task) {
            if (taskCompletionSource.getTask().isComplete()) {
                return;
            }
            if (task.isSuccessful()) {
                Node nodeM84869a = NodeUtilities.m84869a(task.getResult());
                QuerySpec querySpecM83738h = query.m83738h();
                this.f90421f.m84247S(querySpecM83738h, true, true);
                repo.m84210Z(querySpecM83738h.m84695g() ? this.f90421f.f90347p.m84362A(querySpecM83738h.m84693e(), nodeM84869a) : this.f90421f.f90347p.m84366F(querySpecM83738h.m84693e(), nodeM84869a, this.f90421f.m84243O().m84380c0(querySpecM83738h)));
                taskCompletionSource.setResult(InternalHelpers.m83718a(query.m83736f(), IndexedNode.m84846e(nodeM84869a, query.m83738h().m84691c())));
                this.f90421f.m84247S(querySpecM83738h, false, true);
                return;
            }
            if (dataSnapshot.m83677b()) {
                taskCompletionSource.setResult(dataSnapshot);
                return;
            }
            Exception exception = task.getException();
            Objects.requireNonNull(exception);
            taskCompletionSource.setException(exception);
        }

        @Override // java.lang.Runnable
        public void run() {
            Node nodeM84371N = this.f90421f.f90347p.m84371N(this.f90418b.m83738h());
            if (nodeM84371N != null) {
                this.f90419c.setResult(InternalHelpers.m83718a(this.f90418b.m83736f(), IndexedNode.m84845d(nodeM84371N)));
                return;
            }
            this.f90421f.f90347p.m84379a0(this.f90418b.m83738h());
            final DataSnapshot dataSnapshotM84374R = this.f90421f.f90347p.m84374R(this.f90418b);
            if (dataSnapshotM84374R.m83677b()) {
                Repo repo = this.f90421f;
                final TaskCompletionSource taskCompletionSource = this.f90419c;
                repo.m84256i0(new Runnable() { // from class: com.google.firebase.database.core.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        taskCompletionSource.trySetResult(dataSnapshotM84374R);
                    }
                }, 3000L);
            }
            Task taskMo83941d = this.f90421f.f90334c.mo83941d(this.f90418b.m83735e().m84186e(), this.f90418b.m83738h().m84692d().m84680i());
            ScheduledExecutorService scheduledExecutorServiceM84538d = ((DefaultRunLoop) this.f90421f.f90340i.m84163v()).m84538d();
            final TaskCompletionSource taskCompletionSource2 = this.f90419c;
            final Query query = this.f90418b;
            final Repo repo2 = this.f90420d;
            taskMo83941d.addOnCompleteListener(scheduledExecutorServiceM84538d, new OnCompleteListener() { // from class: com.google.firebase.database.core.e
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.f90572a.m84271d(taskCompletionSource2, dataSnapshotM84374R, query, repo2, task);
                }
            });
        }
    }

    private static class TransactionData implements Comparable<TransactionData> {

        /* JADX INFO: renamed from: b */
        private Path f90422b;

        /* JADX INFO: renamed from: c */
        private Transaction.Handler f90423c;

        /* JADX INFO: renamed from: d */
        private ValueEventListener f90424d;

        /* JADX INFO: renamed from: f */
        private TransactionStatus f90425f;

        /* JADX INFO: renamed from: g */
        private long f90426g;

        /* JADX INFO: renamed from: h */
        private boolean f90427h;

        /* JADX INFO: renamed from: i */
        private int f90428i;

        /* JADX INFO: renamed from: j */
        private DatabaseError f90429j;

        /* JADX INFO: renamed from: k */
        private long f90430k;

        /* JADX INFO: renamed from: l */
        private Node f90431l;

        /* JADX INFO: renamed from: m */
        private Node f90432m;

        /* JADX INFO: renamed from: n */
        private Node f90433n;

        private TransactionData(Path path, Transaction.Handler handler, ValueEventListener valueEventListener, TransactionStatus transactionStatus, boolean z2, long j3) {
            this.f90422b = path;
            this.f90423c = handler;
            this.f90424d = valueEventListener;
            this.f90425f = transactionStatus;
            this.f90428i = 0;
            this.f90427h = z2;
            this.f90426g = j3;
            this.f90429j = null;
            this.f90431l = null;
            this.f90432m = null;
            this.f90433n = null;
        }

        /* JADX INFO: renamed from: m */
        static /* synthetic */ int m84283m(TransactionData transactionData) {
            int i3 = transactionData.f90428i;
            transactionData.f90428i = i3 + 1;
            return i3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int compareTo(TransactionData transactionData) {
            long j3 = this.f90426g;
            long j4 = transactionData.f90426g;
            if (j3 < j4) {
                return -1;
            }
            return j3 == j4 ? 0 : 1;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum TransactionStatus {
        INITIALIZING,
        RUN,
        SENT,
        COMPLETED,
        SENT_NEEDS_ABORT,
        NEEDS_ABORT
    }

    Repo(RepoInfo repoInfo, Context context, FirebaseDatabase firebaseDatabase) {
        this.f90332a = repoInfo;
        this.f90340i = context;
        this.f90348q = firebaseDatabase;
        this.f90341j = context.m84159q("RepoOperation");
        this.f90342k = context.m84159q("Transaction");
        this.f90343l = context.m84159q("DataOperation");
        this.f90339h = new EventRaiser(context);
        m84257j0(new Runnable() { // from class: com.google.firebase.database.core.Repo.1
            @Override // java.lang.Runnable
            public void run() {
                Repo.this.m84203I();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m84200D(long j3, Path path, DatabaseError databaseError) {
        if (databaseError == null || databaseError.m83688f() != -25) {
            List listM84381s = this.f90347p.m84381s(j3, !(databaseError == null), true, this.f90333b);
            if (listM84381s.size() > 0) {
                m84213e0(path);
            }
            m84210Z(listM84381s);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m84201F(final List list, Tree tree) {
        List list2 = (List) tree.m84575g();
        if (list2 != null) {
            list.addAll(list2);
        }
        tree.m84571c(new Tree.TreeVisitor<List<TransactionData>>() { // from class: com.google.firebase.database.core.Repo.22
            @Override // com.google.firebase.database.core.utilities.Tree.TreeVisitor
            /* JADX INFO: renamed from: a */
            public void mo84263a(Tree tree2) {
                Repo.this.m84201F(list, tree2);
            }
        });
    }

    /* JADX INFO: renamed from: G */
    private List m84202G(Tree tree) {
        ArrayList arrayList = new ArrayList();
        m84201F(arrayList, tree);
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m84203I() {
        RepoInfo repoInfo = this.f90332a;
        this.f90334c = this.f90340i.m84150E(new HostInfo(repoInfo.f90441a, repoInfo.f90443c, repoInfo.f90442b), this);
        this.f90340i.m84156m().mo83759a(((DefaultRunLoop) this.f90340i.m84163v()).m84538d(), new TokenProvider.TokenChangeListener() { // from class: com.google.firebase.database.core.Repo.2
            @Override // com.google.firebase.database.core.TokenProvider.TokenChangeListener
            /* JADX INFO: renamed from: a */
            public void mo84264a(String str) {
                Repo.this.f90341j.m84761b("Auth token changed, triggering auth token refresh", new Object[0]);
                Repo.this.f90334c.mo83951r(str);
            }
        });
        this.f90340i.m84155l().mo83759a(((DefaultRunLoop) this.f90340i.m84163v()).m84538d(), new TokenProvider.TokenChangeListener() { // from class: com.google.firebase.database.core.Repo.3
            @Override // com.google.firebase.database.core.TokenProvider.TokenChangeListener
            /* JADX INFO: renamed from: a */
            public void mo84264a(String str) {
                Repo.this.f90341j.m84761b("App check token changed, triggering app check token refresh", new Object[0]);
                Repo.this.f90334c.mo83952s(str);
            }
        });
        this.f90334c.initialize();
        PersistenceManager persistenceManagerM84162t = this.f90340i.m84162t(this.f90332a.f90441a);
        this.f90335d = new SnapshotHolder();
        this.f90336e = new SparseSnapshotTree();
        this.f90337f = new Tree();
        this.f90346o = new SyncTree(this.f90340i, new NoopPersistenceManager(), new SyncTree.ListenProvider() { // from class: com.google.firebase.database.core.Repo.4
            @Override // com.google.firebase.database.core.SyncTree.ListenProvider
            /* JADX INFO: renamed from: a */
            public void mo84266a(final QuerySpec querySpec, Tag tag, ListenHashProvider listenHashProvider, final SyncTree.CompletionListener completionListener) {
                Repo.this.m84257j0(new Runnable() { // from class: com.google.firebase.database.core.Repo.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Node nodeM84311a = Repo.this.f90335d.m84311a(querySpec.m84693e());
                        if (nodeM84311a.isEmpty()) {
                            return;
                        }
                        Repo.this.m84210Z(Repo.this.f90346o.m84362A(querySpec.m84693e(), nodeM84311a));
                        completionListener.mo84402d(null);
                    }
                });
            }

            @Override // com.google.firebase.database.core.SyncTree.ListenProvider
            /* JADX INFO: renamed from: b */
            public void mo84267b(QuerySpec querySpec, Tag tag) {
            }
        });
        this.f90347p = new SyncTree(this.f90340i, persistenceManagerM84162t, new SyncTree.ListenProvider() { // from class: com.google.firebase.database.core.Repo.5
            @Override // com.google.firebase.database.core.SyncTree.ListenProvider
            /* JADX INFO: renamed from: a */
            public void mo84266a(QuerySpec querySpec, Tag tag, ListenHashProvider listenHashProvider, final SyncTree.CompletionListener completionListener) {
                Repo.this.f90334c.mo83939a(querySpec.m84693e().m84186e(), querySpec.m84692d().m84680i(), listenHashProvider, tag != null ? Long.valueOf(tag.m84404a()) : null, new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.5.1
                    @Override // com.google.firebase.database.connection.RequestResultCallback
                    /* JADX INFO: renamed from: a */
                    public void mo84060a(String str, String str2) {
                        Repo.this.m84210Z(completionListener.mo84402d(Repo.m84204J(str, str2)));
                    }
                });
            }

            @Override // com.google.firebase.database.core.SyncTree.ListenProvider
            /* JADX INFO: renamed from: b */
            public void mo84267b(QuerySpec querySpec, Tag tag) {
                Repo.this.f90334c.mo83940c(querySpec.m84693e().m84186e(), querySpec.m84692d().m84680i());
            }
        });
        m84214f0(persistenceManagerM84162t);
        ChildKey childKey = Constants.f90302c;
        Boolean bool = Boolean.FALSE;
        m84231r0(childKey, bool);
        m84231r0(Constants.f90303d, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static DatabaseError m84204J(String str, String str2) {
        if (str != null) {
            return DatabaseError.m83686d(str, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    private Tree m84205K(Path path) {
        Tree treeM84579k = this.f90337f;
        while (!path.isEmpty() && treeM84579k.m84575g() == null) {
            treeM84579k = treeM84579k.m84579k(new Path(path.m84192n()));
            path = path.m84194u();
        }
        return treeM84579k;
    }

    /* JADX INFO: renamed from: L */
    private Node m84206L(Path path) {
        return m84207M(path, new ArrayList());
    }

    /* JADX INFO: renamed from: M */
    private Node m84207M(Path path, List list) {
        Node nodeM84370J = this.f90347p.m84370J(path, list);
        return nodeM84370J == null ? EmptyNode.m84834k() : nodeM84370J;
    }

    /* JADX INFO: renamed from: N */
    private long m84208N() {
        long j3 = this.f90345n;
        this.f90345n = 1 + j3;
        return j3;
    }

    /* JADX INFO: renamed from: T */
    private long m84209T() {
        long j3 = this.f90350s;
        this.f90350s = 1 + j3;
        return j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public void m84210Z(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.f90339h.m84670b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public void m84211a0(Tree tree) {
        List list = (List) tree.m84575g();
        if (list != null) {
            int i3 = 0;
            while (i3 < list.size()) {
                if (((TransactionData) list.get(i3)).f90425f == TransactionStatus.COMPLETED) {
                    list.remove(i3);
                } else {
                    i3++;
                }
            }
            if (list.size() > 0) {
                tree.m84578j(list);
            } else {
                tree.m84578j(null);
            }
        }
        tree.m84571c(new Tree.TreeVisitor<List<TransactionData>>() { // from class: com.google.firebase.database.core.Repo.19
            @Override // com.google.firebase.database.core.utilities.Tree.TreeVisitor
            /* JADX INFO: renamed from: a */
            public void mo84263a(Tree tree2) {
                Repo.this.m84211a0(tree2);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0033 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d0 */
    private void m84212d0(List list, Path path) {
        int i3;
        final DatabaseError databaseErrorM83685c;
        DatabaseError databaseErrorM83684b;
        Transaction.Result resultM83742a;
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((TransactionData) it.next()).f90430k));
        }
        Iterator it2 = list.iterator();
        while (true) {
            i3 = 0;
            if (!it2.hasNext()) {
                break;
            }
            final TransactionData transactionData = (TransactionData) it2.next();
            Path pathM84185s = Path.m84185s(path, transactionData.f90422b);
            ArrayList arrayList3 = new ArrayList();
            Utilities.m84587f(pathM84185s != null);
            if (transactionData.f90425f == TransactionStatus.NEEDS_ABORT) {
                databaseErrorM83685c = transactionData.f90429j;
                if (databaseErrorM83685c.m83688f() != -25) {
                    arrayList3.addAll(this.f90347p.m84381s(transactionData.f90430k, true, false, this.f90333b));
                }
            } else {
                if (transactionData.f90425f == TransactionStatus.RUN) {
                    if (transactionData.f90428i >= 25) {
                        databaseErrorM83685c = DatabaseError.m83685c("maxretries");
                        arrayList3.addAll(this.f90347p.m84381s(transactionData.f90430k, true, false, this.f90333b));
                    } else {
                        Node nodeM84207M = m84207M(transactionData.f90422b, arrayList2);
                        transactionData.f90431l = nodeM84207M;
                        try {
                            resultM83742a = transactionData.f90423c.m83744b(InternalHelpers.m83719b(nodeM84207M));
                            databaseErrorM83684b = null;
                        } catch (Throwable th) {
                            this.f90341j.m84762c("Caught Throwable.", th);
                            databaseErrorM83684b = DatabaseError.m83684b(th);
                            resultM83742a = Transaction.m83742a();
                        }
                        if (resultM83742a.m83746b()) {
                            long j3 = transactionData.f90430k;
                            Long lValueOf = Long.valueOf(j3);
                            Map mapM84302c = ServerValues.m84302c(this.f90333b);
                            Node nodeM83745a = resultM83742a.m83745a();
                            Node nodeM84308i = ServerValues.m84308i(nodeM83745a, nodeM84207M, mapM84302c);
                            transactionData.f90432m = nodeM83745a;
                            transactionData.f90433n = nodeM84308i;
                            transactionData.f90430k = m84208N();
                            arrayList2.remove(lValueOf);
                            arrayList3.addAll(this.f90347p.m84369I(transactionData.f90422b, nodeM83745a, nodeM84308i, transactionData.f90430k, transactionData.f90427h, false));
                            arrayList3.addAll(this.f90347p.m84381s(j3, true, false, this.f90333b));
                        } else {
                            arrayList3.addAll(this.f90347p.m84381s(transactionData.f90430k, true, false, this.f90333b));
                            databaseErrorM83685c = databaseErrorM83684b;
                        }
                    }
                }
                databaseErrorM83685c = null;
                m84210Z(arrayList3);
                if (i3 != 0) {
                    transactionData.f90425f = TransactionStatus.COMPLETED;
                    final DataSnapshot dataSnapshotM83718a = InternalHelpers.m83718a(InternalHelpers.m83720c(this, transactionData.f90422b), IndexedNode.m84845d(transactionData.f90431l));
                    m84257j0(new Runnable() { // from class: com.google.firebase.database.core.Repo.20
                        @Override // java.lang.Runnable
                        public void run() {
                            Repo repo = Repo.this;
                            repo.m84254c0(new ValueEventRegistration(repo, transactionData.f90424d, QuerySpec.m84689a(transactionData.f90422b)));
                        }
                    });
                    arrayList.add(new Runnable() { // from class: com.google.firebase.database.core.Repo.21
                        @Override // java.lang.Runnable
                        public void run() {
                            transactionData.f90423c.m83743a(databaseErrorM83685c, false, dataSnapshotM83718a);
                        }
                    });
                }
            }
            i3 = 1;
            m84210Z(arrayList3);
            if (i3 != 0) {
                transactionData.f90425f = TransactionStatus.COMPLETED;
                final DataSnapshot dataSnapshotM83718a2 = InternalHelpers.m83718a(InternalHelpers.m83720c(this, transactionData.f90422b), IndexedNode.m84845d(transactionData.f90431l));
                m84257j0(new Runnable() { // from class: com.google.firebase.database.core.Repo.20
                    @Override // java.lang.Runnable
                    public void run() {
                        Repo repo = Repo.this;
                        repo.m84254c0(new ValueEventRegistration(repo, transactionData.f90424d, QuerySpec.m84689a(transactionData.f90422b)));
                    }
                });
                arrayList.add(new Runnable() { // from class: com.google.firebase.database.core.Repo.21
                    @Override // java.lang.Runnable
                    public void run() {
                        transactionData.f90423c.m83743a(databaseErrorM83685c, false, dataSnapshotM83718a2);
                    }
                });
            }
        }
        m84211a0(this.f90337f);
        while (i3 < arrayList.size()) {
            m84252Y((Runnable) arrayList.get(i3));
            i3++;
        }
        m84221k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public Path m84213e0(Path path) {
        Tree treeM84205K = m84205K(path);
        Path pathM84574f = treeM84205K.m84574f();
        m84212d0(m84202G(treeM84205K), pathM84574f);
        return pathM84574f;
    }

    /* JADX INFO: renamed from: f0 */
    private void m84214f0(PersistenceManager persistenceManager) {
        List<UserWriteRecord> listMo84474a = persistenceManager.mo84474a();
        Map mapM84302c = ServerValues.m84302c(this.f90333b);
        long jM84411d = Long.MIN_VALUE;
        for (final UserWriteRecord userWriteRecord : listMo84474a) {
            RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.6
                @Override // com.google.firebase.database.connection.RequestResultCallback
                /* JADX INFO: renamed from: a */
                public void mo84060a(String str, String str2) {
                    DatabaseError databaseErrorM84204J = Repo.m84204J(str, str2);
                    Repo.this.m84233s0("Persisted write", userWriteRecord.m84410c(), databaseErrorM84204J);
                    Repo.this.m84200D(userWriteRecord.m84411d(), userWriteRecord.m84410c(), databaseErrorM84204J);
                }
            };
            if (jM84411d >= userWriteRecord.m84411d()) {
                throw new IllegalStateException("Write ids were not in order.");
            }
            jM84411d = userWriteRecord.m84411d();
            this.f90345n = userWriteRecord.m84411d() + 1;
            if (userWriteRecord.m84412e()) {
                if (this.f90341j.m84764f()) {
                    this.f90341j.m84761b("Restoring overwrite with id " + userWriteRecord.m84411d(), new Object[0]);
                }
                this.f90334c.mo83944h(userWriteRecord.m84410c().m84186e(), userWriteRecord.m84409b().mo84799k0(true), requestResultCallback);
                this.f90347p.m84369I(userWriteRecord.m84410c(), userWriteRecord.m84409b(), ServerValues.m84306g(userWriteRecord.m84409b(), this.f90347p, userWriteRecord.m84410c(), mapM84302c), userWriteRecord.m84411d(), true, false);
            } else {
                if (this.f90341j.m84764f()) {
                    this.f90341j.m84761b("Restoring merge with id " + userWriteRecord.m84411d(), new Object[0]);
                }
                this.f90334c.mo83946l(userWriteRecord.m84410c().m84186e(), userWriteRecord.m84408a().m84126o(true), requestResultCallback);
                this.f90347p.m84368H(userWriteRecord.m84410c(), userWriteRecord.m84408a(), ServerValues.m84305f(userWriteRecord.m84408a(), this.f90347p, userWriteRecord.m84410c(), mapM84302c), userWriteRecord.m84411d(), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public Path m84215g(Path path, final int i3) {
        Path pathM84574f = m84205K(path).m84574f();
        if (this.f90342k.m84764f()) {
            this.f90341j.m84761b("Aborting transactions for path: " + path + ". Affected: " + pathM84574f, new Object[0]);
        }
        Tree treeM84579k = this.f90337f.m84579k(path);
        treeM84579k.m84569a(new Tree.TreeFilter<List<TransactionData>>() { // from class: com.google.firebase.database.core.Repo.23
            @Override // com.google.firebase.database.core.utilities.Tree.TreeFilter
            /* JADX INFO: renamed from: a */
            public boolean mo84265a(Tree tree) {
                Repo.this.m84216h(tree, i3);
                return false;
            }
        });
        m84216h(treeM84579k, i3);
        treeM84579k.m84572d(new Tree.TreeVisitor<List<TransactionData>>() { // from class: com.google.firebase.database.core.Repo.24
            @Override // com.google.firebase.database.core.utilities.Tree.TreeVisitor
            /* JADX INFO: renamed from: a */
            public void mo84263a(Tree tree) {
                Repo.this.m84216h(tree, i3);
            }
        });
        return pathM84574f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m84216h(Tree tree, int i3) {
        final DatabaseError databaseErrorM83683a;
        List list = (List) tree.m84575g();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            if (i3 == -9) {
                databaseErrorM83683a = DatabaseError.m83685c("overriddenBySet");
            } else {
                Utilities.m84588g(i3 == -25, "Unknown transaction abort reason: " + i3);
                databaseErrorM83683a = DatabaseError.m83683a(-25);
            }
            int i4 = -1;
            for (int i5 = 0; i5 < list.size(); i5++) {
                final TransactionData transactionData = (TransactionData) list.get(i5);
                TransactionStatus transactionStatus = transactionData.f90425f;
                TransactionStatus transactionStatus2 = TransactionStatus.SENT_NEEDS_ABORT;
                if (transactionStatus != transactionStatus2) {
                    if (transactionData.f90425f == TransactionStatus.SENT) {
                        Utilities.m84587f(i4 == i5 + (-1));
                        transactionData.f90425f = transactionStatus2;
                        transactionData.f90429j = databaseErrorM83683a;
                        i4 = i5;
                    } else {
                        Utilities.m84587f(transactionData.f90425f == TransactionStatus.RUN);
                        m84254c0(new ValueEventRegistration(this, transactionData.f90424d, QuerySpec.m84689a(transactionData.f90422b)));
                        if (i3 == -9) {
                            arrayList.addAll(this.f90347p.m84381s(transactionData.f90430k, true, false, this.f90333b));
                        } else {
                            Utilities.m84588g(i3 == -25, "Unknown transaction abort reason: " + i3);
                        }
                        arrayList2.add(new Runnable() { // from class: com.google.firebase.database.core.Repo.25
                            @Override // java.lang.Runnable
                            public void run() {
                                transactionData.f90423c.m83743a(databaseErrorM83683a, false, null);
                            }
                        });
                    }
                }
            }
            if (i4 == -1) {
                tree.m84578j(null);
            } else {
                tree.m84578j(list.subList(0, i4 + 1));
            }
            m84210Z(arrayList);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                m84252Y((Runnable) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m84217h0() {
        final Map mapM84302c = ServerValues.m84302c(this.f90333b);
        final ArrayList arrayList = new ArrayList();
        this.f90336e.m84315b(Path.m84184m(), new SparseSnapshotTree.SparseSnapshotTreeVisitor() { // from class: com.google.firebase.database.core.Repo.14
            @Override // com.google.firebase.database.core.SparseSnapshotTree.SparseSnapshotTreeVisitor
            /* JADX INFO: renamed from: a */
            public void mo84262a(Path path, Node node) {
                arrayList.addAll(Repo.this.f90347p.m84362A(path, ServerValues.m84308i(node, Repo.this.f90347p.m84370J(path, new ArrayList()), mapM84302c)));
                Repo.this.m84213e0(Repo.this.m84215g(path, -9));
            }
        });
        this.f90336e = new SparseSnapshotTree();
        m84210Z(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public void m84221k0() {
        Tree tree = this.f90337f;
        m84211a0(tree);
        m84223l0(tree);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public void m84223l0(Tree tree) {
        if (((List) tree.m84575g()) == null) {
            if (tree.m84576h()) {
                tree.m84571c(new Tree.TreeVisitor<List<TransactionData>>() { // from class: com.google.firebase.database.core.Repo.17
                    @Override // com.google.firebase.database.core.utilities.Tree.TreeVisitor
                    /* JADX INFO: renamed from: a */
                    public void mo84263a(Tree tree2) {
                        Repo.this.m84223l0(tree2);
                    }
                });
                return;
            }
            return;
        }
        List listM84202G = m84202G(tree);
        Utilities.m84587f(listM84202G.size() > 0);
        Boolean bool = Boolean.TRUE;
        Iterator it = listM84202G.iterator();
        while (it.hasNext()) {
            if (((TransactionData) it.next()).f90425f != TransactionStatus.RUN) {
                bool = Boolean.FALSE;
                break;
            }
        }
        if (bool.booleanValue()) {
            m84225m0(listM84202G, tree.m84574f());
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m84225m0(final List list, final Path path) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((TransactionData) it.next()).f90430k));
        }
        Node nodeM84207M = m84207M(path, arrayList);
        String hash = !this.f90338g ? nodeM84207M.getHash() : "badhash";
        Iterator it2 = list.iterator();
        while (true) {
            boolean z2 = true;
            if (!it2.hasNext()) {
                this.f90334c.mo83947n(path.m84186e(), nodeM84207M.mo84799k0(true), hash, new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.18
                    @Override // com.google.firebase.database.connection.RequestResultCallback
                    /* JADX INFO: renamed from: a */
                    public void mo84060a(String str, String str2) {
                        DatabaseError databaseErrorM84204J = Repo.m84204J(str, str2);
                        Repo.this.m84233s0("Transaction", path, databaseErrorM84204J);
                        ArrayList arrayList2 = new ArrayList();
                        if (databaseErrorM84204J != null) {
                            if (databaseErrorM84204J.m83688f() == -1) {
                                for (TransactionData transactionData : list) {
                                    if (transactionData.f90425f == TransactionStatus.SENT_NEEDS_ABORT) {
                                        transactionData.f90425f = TransactionStatus.NEEDS_ABORT;
                                    } else {
                                        transactionData.f90425f = TransactionStatus.RUN;
                                    }
                                }
                            } else {
                                for (TransactionData transactionData2 : list) {
                                    transactionData2.f90425f = TransactionStatus.NEEDS_ABORT;
                                    transactionData2.f90429j = databaseErrorM84204J;
                                }
                            }
                            Repo.this.m84213e0(path);
                            return;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (final TransactionData transactionData3 : list) {
                            transactionData3.f90425f = TransactionStatus.COMPLETED;
                            arrayList2.addAll(Repo.this.f90347p.m84381s(transactionData3.f90430k, false, false, Repo.this.f90333b));
                            final DataSnapshot dataSnapshotM83718a = InternalHelpers.m83718a(InternalHelpers.m83720c(this, transactionData3.f90422b), IndexedNode.m84845d(transactionData3.f90433n));
                            arrayList3.add(new Runnable() { // from class: com.google.firebase.database.core.Repo.18.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    transactionData3.f90423c.m83743a(null, true, dataSnapshotM83718a);
                                }
                            });
                            Repo repo = Repo.this;
                            repo.m84254c0(new ValueEventRegistration(repo, transactionData3.f90424d, QuerySpec.m84689a(transactionData3.f90422b)));
                        }
                        Repo repo2 = Repo.this;
                        repo2.m84211a0(repo2.f90337f.m84579k(path));
                        Repo.this.m84221k0();
                        this.m84210Z(arrayList2);
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            Repo.this.m84252Y((Runnable) arrayList3.get(i3));
                        }
                    }
                });
                return;
            }
            TransactionData transactionData = (TransactionData) it2.next();
            if (transactionData.f90425f != TransactionStatus.RUN) {
                z2 = false;
            }
            Utilities.m84587f(z2);
            transactionData.f90425f = TransactionStatus.SENT;
            TransactionData.m84283m(transactionData);
            nodeM84207M = nodeM84207M.mo84791W(Path.m84185s(path, transactionData.f90422b), transactionData.f90432m);
        }
    }

    /* JADX INFO: renamed from: r0 */
    private void m84231r0(ChildKey childKey, Object obj) {
        if (childKey.equals(Constants.f90301b)) {
            this.f90333b.m84564b(((Long) obj).longValue());
        }
        Path path = new Path(Constants.f90300a, childKey);
        try {
            Node nodeM84869a = NodeUtilities.m84869a(obj);
            this.f90335d.m84313c(path, nodeM84869a);
            m84210Z(this.f90346o.m84362A(path, nodeM84869a));
        } catch (DatabaseException e3) {
            this.f90341j.m84762c("Failed to parse info update", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public void m84233s0(String str, Path path, DatabaseError databaseError) {
        if (databaseError == null || databaseError.m83688f() == -1 || databaseError.m83688f() == -25) {
            return;
        }
        this.f90341j.m84765i(str + " at " + path.toString() + " failed: " + databaseError.toString());
    }

    /* JADX INFO: renamed from: E */
    public void m84241E(EventRegistration eventRegistration) {
        ChildKey childKeyM84192n = eventRegistration.mo84111e().m84693e().m84192n();
        m84210Z((childKeyM84192n == null || !childKeyM84192n.equals(Constants.f90300a)) ? this.f90347p.m84382t(eventRegistration) : this.f90346o.m84382t(eventRegistration));
    }

    /* JADX INFO: renamed from: H */
    void m84242H(final DatabaseReference.CompletionListener completionListener, final DatabaseError databaseError, Path path) {
        if (completionListener != null) {
            ChildKey childKeyM84191l = path.m84191l();
            final DatabaseReference databaseReferenceM83720c = (childKeyM84191l == null || !childKeyM84191l.m84783k()) ? InternalHelpers.m83720c(this, path) : InternalHelpers.m83720c(this, path.m84193p());
            m84252Y(new Runnable() { // from class: com.google.firebase.database.core.Repo.7
                @Override // java.lang.Runnable
                public void run() {
                    completionListener.mo83707a(databaseError, databaseReferenceM83720c);
                }
            });
        }
    }

    /* JADX INFO: renamed from: O */
    SyncTree m84243O() {
        return this.f90347p;
    }

    /* JADX INFO: renamed from: P */
    boolean m84244P() {
        return (this.f90346o.m84372O() && this.f90347p.m84372O()) ? false : true;
    }

    /* JADX INFO: renamed from: Q */
    void m84245Q() {
        this.f90334c.mo83948o("repo_interrupt");
    }

    /* JADX INFO: renamed from: R */
    public void m84246R(QuerySpec querySpec, boolean z2) {
        m84247S(querySpec, z2, false);
    }

    /* JADX INFO: renamed from: S */
    public void m84247S(QuerySpec querySpec, boolean z2, boolean z3) {
        Utilities.m84587f(querySpec.m84693e().isEmpty() || !querySpec.m84693e().m84192n().equals(Constants.f90300a));
        this.f90347p.m84373P(querySpec, z2, z3);
    }

    /* JADX INFO: renamed from: U */
    public void m84248U(final Path path, final DatabaseReference.CompletionListener completionListener) {
        this.f90334c.mo83945j(path.m84186e(), new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.13
            @Override // com.google.firebase.database.connection.RequestResultCallback
            /* JADX INFO: renamed from: a */
            public void mo84060a(String str, String str2) {
                DatabaseError databaseErrorM84204J = Repo.m84204J(str, str2);
                if (databaseErrorM84204J == null) {
                    Repo.this.f90336e.m84316c(path);
                }
                Repo.this.m84242H(completionListener, databaseErrorM84204J, path);
            }
        });
    }

    /* JADX INFO: renamed from: V */
    public void m84249V(final Path path, final Node node, final DatabaseReference.CompletionListener completionListener) {
        this.f90334c.mo83950q(path.m84186e(), node.mo84799k0(true), new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.11
            @Override // com.google.firebase.database.connection.RequestResultCallback
            /* JADX INFO: renamed from: a */
            public void mo84060a(String str, String str2) {
                DatabaseError databaseErrorM84204J = Repo.m84204J(str, str2);
                Repo.this.m84233s0("onDisconnect().setValue", path, databaseErrorM84204J);
                if (databaseErrorM84204J == null) {
                    Repo.this.f90336e.m84317d(path, node);
                }
                Repo.this.m84242H(completionListener, databaseErrorM84204J, path);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public void m84250W(final Path path, final Map map, final DatabaseReference.CompletionListener completionListener, Map map2) {
        this.f90334c.mo83943g(path.m84186e(), map2, new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.12
            @Override // com.google.firebase.database.connection.RequestResultCallback
            /* JADX INFO: renamed from: a */
            public void mo84060a(String str, String str2) {
                DatabaseError databaseErrorM84204J = Repo.m84204J(str, str2);
                Repo.this.m84233s0("onDisconnect().updateChildren", path, databaseErrorM84204J);
                if (databaseErrorM84204J == null) {
                    for (Map.Entry entry : map.entrySet()) {
                        Repo.this.f90336e.m84317d(path.m84187g((Path) entry.getKey()), (Node) entry.getValue());
                    }
                }
                Repo.this.m84242H(completionListener, databaseErrorM84204J, path);
            }
        });
    }

    /* JADX INFO: renamed from: X */
    public void m84251X(ChildKey childKey, Object obj) {
        m84231r0(childKey, obj);
    }

    /* JADX INFO: renamed from: Y */
    public void m84252Y(Runnable runnable) {
        this.f90340i.m84151F();
        this.f90340i.m84158o().mo83771b(runnable);
    }

    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    /* JADX INFO: renamed from: a */
    public void mo83953a(boolean z2) {
        m84251X(Constants.f90302c, Boolean.valueOf(z2));
    }

    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    /* JADX INFO: renamed from: b */
    public void mo83954b() {
        m84251X(Constants.f90303d, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: b0 */
    public void m84253b0() {
        if (this.f90341j.m84764f()) {
            this.f90341j.m84761b("Purging writes", new Object[0]);
        }
        m84210Z(this.f90347p.m84376V());
        m84215g(Path.m84184m(), -25);
        this.f90334c.mo83942e();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    /* JADX INFO: renamed from: c */
    public void mo83955c(List list, List list2, Long l2) {
        Path path = new Path(list);
        if (this.f90341j.m84764f()) {
            this.f90341j.m84761b("onRangeMergeUpdate: " + path, new Object[0]);
        }
        if (this.f90343l.m84764f()) {
            this.f90341j.m84761b("onRangeMergeUpdate: " + path + " " + list2, new Object[0]);
        }
        this.f90344m++;
        ArrayList arrayList = new ArrayList(list2.size());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new RangeMerge((com.google.firebase.database.connection.RangeMerge) it.next()));
        }
        List listM84367G = l2 != null ? this.f90347p.m84367G(path, arrayList, new Tag(l2.longValue())) : this.f90347p.m84363B(path, arrayList);
        if (listM84367G.size() > 0) {
            m84213e0(path);
        }
        m84210Z(listM84367G);
    }

    /* JADX INFO: renamed from: c0 */
    public void m84254c0(EventRegistration eventRegistration) {
        m84210Z(Constants.f90300a.equals(eventRegistration.mo84111e().m84693e().m84192n()) ? this.f90346o.m84377W(eventRegistration) : this.f90347p.m84377W(eventRegistration));
    }

    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    /* JADX INFO: renamed from: d */
    public void mo83956d() {
        m84251X(Constants.f90303d, Boolean.FALSE);
        m84217h0();
    }

    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    /* JADX INFO: renamed from: e */
    public void mo83957e(List list, Object obj, boolean z2, Long l2) {
        List listM84362A;
        Path path = new Path(list);
        if (this.f90341j.m84764f()) {
            this.f90341j.m84761b("onDataUpdate: " + path, new Object[0]);
        }
        if (this.f90343l.m84764f()) {
            this.f90341j.m84761b("onDataUpdate: " + path + " " + obj, new Object[0]);
        }
        this.f90344m++;
        try {
            if (l2 != null) {
                Tag tag = new Tag(l2.longValue());
                if (z2) {
                    HashMap map = new HashMap();
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        map.put(new Path((String) entry.getKey()), NodeUtilities.m84869a(entry.getValue()));
                    }
                    listM84362A = this.f90347p.m84365E(path, map, tag);
                } else {
                    listM84362A = this.f90347p.m84366F(path, NodeUtilities.m84869a(obj), tag);
                }
            } else if (z2) {
                HashMap map2 = new HashMap();
                for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                    map2.put(new Path((String) entry2.getKey()), NodeUtilities.m84869a(entry2.getValue()));
                }
                listM84362A = this.f90347p.m84385z(path, map2);
            } else {
                listM84362A = this.f90347p.m84362A(path, NodeUtilities.m84869a(obj));
            }
            if (listM84362A.size() > 0) {
                m84213e0(path);
            }
            m84210Z(listM84362A);
        } catch (DatabaseException e3) {
            this.f90341j.m84762c("FIREBASE INTERNAL ERROR", e3);
        }
    }

    @Override // com.google.firebase.database.connection.PersistentConnection.Delegate
    /* JADX INFO: renamed from: f */
    public void mo83958f(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            m84231r0(ChildKey.m84775d((String) entry.getKey()), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: g0 */
    void m84255g0() {
        this.f90334c.mo83949p("repo_interrupt");
    }

    /* JADX INFO: renamed from: i0 */
    public void m84256i0(Runnable runnable, long j3) {
        this.f90340i.m84151F();
        this.f90340i.m84163v().mo84299c(runnable, j3);
    }

    /* JADX INFO: renamed from: j0 */
    public void m84257j0(Runnable runnable) {
        this.f90340i.m84151F();
        this.f90340i.m84163v().mo84298b(runnable);
    }

    /* JADX INFO: renamed from: n0 */
    public void m84258n0(boolean z2) {
        this.f90338g = z2;
    }

    /* JADX INFO: renamed from: o0 */
    public void m84259o0(final Path path, Node node, final DatabaseReference.CompletionListener completionListener) {
        if (this.f90341j.m84764f()) {
            this.f90341j.m84761b("set: " + path, new Object[0]);
        }
        if (this.f90343l.m84764f()) {
            this.f90343l.m84761b("set: " + path + " " + node, new Object[0]);
        }
        Node nodeM84308i = ServerValues.m84308i(node, this.f90347p.m84370J(path, new ArrayList()), ServerValues.m84302c(this.f90333b));
        final long jM84208N = m84208N();
        m84210Z(this.f90347p.m84369I(path, node, nodeM84308i, jM84208N, true, true));
        this.f90334c.mo83944h(path.m84186e(), node.mo84799k0(true), new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.8
            @Override // com.google.firebase.database.connection.RequestResultCallback
            /* JADX INFO: renamed from: a */
            public void mo84060a(String str, String str2) {
                DatabaseError databaseErrorM84204J = Repo.m84204J(str, str2);
                Repo.this.m84233s0("setValue", path, databaseErrorM84204J);
                Repo.this.m84200D(jM84208N, path, databaseErrorM84204J);
                Repo.this.m84242H(completionListener, databaseErrorM84204J, path);
            }
        });
        m84213e0(m84215g(path, -9));
    }

    /* JADX INFO: renamed from: p0 */
    public void m84260p0(Path path, final Transaction.Handler handler, boolean z2) {
        final DatabaseError databaseErrorM83684b;
        Transaction.Result resultM83742a;
        if (this.f90341j.m84764f()) {
            this.f90341j.m84761b("transaction: " + path, new Object[0]);
        }
        if (this.f90343l.m84764f()) {
            this.f90341j.m84761b("transaction: " + path, new Object[0]);
        }
        if (this.f90340i.m84149C() && !this.f90349r) {
            this.f90349r = true;
            this.f90342k.m84763e("runTransaction() usage detected while persistence is enabled. Please be aware that transactions *will not* be persisted across database restarts.  See https://www.firebase.com/docs/android/guide/offline-capabilities.html#section-handling-transactions-offline for more details.");
        }
        DatabaseReference databaseReferenceM83720c = InternalHelpers.m83720c(this, path);
        ValueEventListener valueEventListener = new ValueEventListener() { // from class: com.google.firebase.database.core.Repo.15
            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: a */
            public void mo83700a(DatabaseError databaseError) {
            }

            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: b */
            public void mo83701b(DataSnapshot dataSnapshot) {
            }
        };
        m84241E(new ValueEventRegistration(this, valueEventListener, databaseReferenceM83720c.m83738h()));
        TransactionData transactionData = new TransactionData(path, handler, valueEventListener, TransactionStatus.INITIALIZING, z2, m84209T());
        Node nodeM84206L = m84206L(path);
        transactionData.f90431l = nodeM84206L;
        try {
            resultM83742a = handler.m83744b(InternalHelpers.m83719b(nodeM84206L));
            if (resultM83742a == null) {
                throw new NullPointerException("Transaction returned null as result");
            }
            databaseErrorM83684b = null;
        } catch (Throwable th) {
            this.f90341j.m84762c("Caught Throwable.", th);
            databaseErrorM83684b = DatabaseError.m83684b(th);
            resultM83742a = Transaction.m83742a();
        }
        if (!resultM83742a.m83746b()) {
            transactionData.f90432m = null;
            transactionData.f90433n = null;
            final DataSnapshot dataSnapshotM83718a = InternalHelpers.m83718a(databaseReferenceM83720c, IndexedNode.m84845d(transactionData.f90431l));
            m84252Y(new Runnable() { // from class: com.google.firebase.database.core.Repo.16
                @Override // java.lang.Runnable
                public void run() {
                    handler.m83743a(databaseErrorM83684b, false, dataSnapshotM83718a);
                }
            });
            return;
        }
        transactionData.f90425f = TransactionStatus.RUN;
        Tree treeM84579k = this.f90337f.m84579k(path);
        List arrayList = (List) treeM84579k.m84575g();
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(transactionData);
        treeM84579k.m84578j(arrayList);
        Map mapM84302c = ServerValues.m84302c(this.f90333b);
        Node nodeM83745a = resultM83742a.m83745a();
        Node nodeM84308i = ServerValues.m84308i(nodeM83745a, transactionData.f90431l, mapM84302c);
        transactionData.f90432m = nodeM83745a;
        transactionData.f90433n = nodeM84308i;
        transactionData.f90430k = m84208N();
        m84210Z(this.f90347p.m84369I(path, nodeM83745a, nodeM84308i, transactionData.f90430k, z2, false));
        m84221k0();
    }

    /* JADX INFO: renamed from: q0 */
    public void m84261q0(final Path path, CompoundWrite compoundWrite, final DatabaseReference.CompletionListener completionListener, Map map) {
        if (this.f90341j.m84764f()) {
            this.f90341j.m84761b("update: " + path, new Object[0]);
        }
        if (this.f90343l.m84764f()) {
            this.f90343l.m84761b("update: " + path + " " + map, new Object[0]);
        }
        if (compoundWrite.isEmpty()) {
            if (this.f90341j.m84764f()) {
                this.f90341j.m84761b("update called with no changes. No-op", new Object[0]);
            }
            m84242H(completionListener, null, path);
            return;
        }
        CompoundWrite compoundWriteM84305f = ServerValues.m84305f(compoundWrite, this.f90347p, path, ServerValues.m84302c(this.f90333b));
        final long jM84208N = m84208N();
        m84210Z(this.f90347p.m84368H(path, compoundWrite, compoundWriteM84305f, jM84208N, true));
        this.f90334c.mo83946l(path.m84186e(), map, new RequestResultCallback() { // from class: com.google.firebase.database.core.Repo.10
            @Override // com.google.firebase.database.connection.RequestResultCallback
            /* JADX INFO: renamed from: a */
            public void mo84060a(String str, String str2) {
                DatabaseError databaseErrorM84204J = Repo.m84204J(str, str2);
                Repo.this.m84233s0("updateChildren", path, databaseErrorM84204J);
                Repo.this.m84200D(jM84208N, path, databaseErrorM84204J);
                Repo.this.m84242H(completionListener, databaseErrorM84204J, path);
            }
        });
        Iterator<Map.Entry<Path, Node>> it = compoundWrite.iterator();
        while (it.hasNext()) {
            m84213e0(m84215g(path.m84187g(it.next().getKey()), -9));
        }
    }

    public String toString() {
        return this.f90332a.toString();
    }
}
