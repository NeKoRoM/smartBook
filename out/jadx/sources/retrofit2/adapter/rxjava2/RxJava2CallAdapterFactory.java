package retrofit2.adapter.rxjava2;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes13.dex */
public final class RxJava2CallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: renamed from: a */
    private final Scheduler f187820a;

    /* JADX INFO: renamed from: b */
    private final boolean f187821b;

    private RxJava2CallAdapterFactory(Scheduler scheduler, boolean z2) {
        this.f187820a = scheduler;
        this.f187821b = z2;
    }

    /* JADX INFO: renamed from: d */
    public static RxJava2CallAdapterFactory m165569d() {
        return new RxJava2CallAdapterFactory(null, false);
    }

    @Override // retrofit2.CallAdapter.Factory
    /* JADX INFO: renamed from: a */
    public CallAdapter mo165443a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        Type typeM165441b;
        boolean z2;
        boolean z3;
        String str;
        Class clsM165442c = CallAdapter.Factory.m165442c(type);
        if (clsM165442c == Completable.class) {
            return new RxJava2CallAdapter(Void.class, this.f187820a, this.f187821b, false, true, false, false, false, true);
        }
        boolean z4 = clsM165442c == Flowable.class;
        boolean z5 = clsM165442c == Single.class;
        boolean z6 = clsM165442c == Maybe.class;
        if (clsM165442c != Observable.class && !z4 && !z5 && !z6) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (z4) {
                str = "Flowable";
            } else if (z5) {
                str = "Single";
            } else {
                str = z6 ? "Maybe" : "Observable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeM165441b2 = CallAdapter.Factory.m165441b(0, (ParameterizedType) type);
        Class clsM165442c2 = CallAdapter.Factory.m165442c(typeM165441b2);
        if (clsM165442c2 != Response.class) {
            if (clsM165442c2 != Result.class) {
                typeM165441b = typeM165441b2;
                z2 = false;
                z3 = true;
            } else {
                if (!(typeM165441b2 instanceof ParameterizedType)) {
                    throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
                }
                typeM165441b = CallAdapter.Factory.m165441b(0, (ParameterizedType) typeM165441b2);
                z2 = true;
            }
            return new RxJava2CallAdapter(typeM165441b, this.f187820a, this.f187821b, z2, z3, z4, z5, z6, false);
        }
        if (!(typeM165441b2 instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        typeM165441b = CallAdapter.Factory.m165441b(0, (ParameterizedType) typeM165441b2);
        z2 = false;
        z3 = false;
        return new RxJava2CallAdapter(typeM165441b, this.f187820a, this.f187821b, z2, z3, z4, z5, z6, false);
    }
}
