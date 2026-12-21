package sereen.awad.safinalproject.ViewModel;

import android.app.Application;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import sereen.awad.safinalproject.ViewPkg.RegisterActivity;
import sereen.awad.safinalproject.model.MyUserTable.MyUser;
import sereen.awad.safinalproject.repositories.UserRepository;

/*
 * نموذج عرض المستخدمين (UserViewModel)
 * مسئول عن تجهيز وإدارة البيانات المتعلقة بالمستخدمين (MyUser) لصالح واجهات المستخدم (Views/Activities).
 * يقوم بالاحتفاظ بالبيانات وتجاوز عمليات إعادة إنشاء النشاط (Configuration Changes)
 * ويتعامل مع {@link UserRepository} لتنفيذ العمليات المختلفة.
 */
public class UserViewModel extends AndroidViewModel {
    private final UserRepository repository;
    private final LiveData<List<MyUser>> allUsers;

    /*
     * منشئ الكلاس (Constructor).
     * يقوم بتهيئة المستودع (UserRepository) وجلب قائمة جميع المستخدمين الأولية.
     *
     * @param application سياق التطبيق (Application Context) الممرر للـ AndroidViewModel.
     */
    public UserViewModel(@NonNull Application application, LiveData<List<MyUser>> allUsers) {
        super(application);
        repository = new UserRepository(application);
        this.allUsers = allUsers;
    }

  public LiveData<MyUser>registerUser(MyUser user) {
        return repository.registerUser(user);
  }
    public LiveData<MyUser> login(String email, String password) {
        return repository.login(email, password);
    }

        /*
     * جلب جميع المستخدمين كـ LiveData لمراقبتها من واجهة المستخدم.
     *
     * @return قائمة بجميع المستخدمين محدثة تلقائياً.
     */
    public LiveData<List<MyUser>> getAllUsers() {
        return allUsers;
    }


}
