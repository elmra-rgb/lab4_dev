# LAB 4 – Manipulation Dynamique des Fragments avec FragmentManager et FragmentTransaction 🧩

## Aperçu de l'application

Une application Android démontrant la manipulation dynamique des fragments. Elle permet de naviguer entre deux fragments différents via des boutons de contrôle, avec gestion complète du cycle de vie et sauvegarde d'état. Le premier fragment affiche un message interactif, tandis que le second propose une barre de progression modifiable.

| Fragment 1 (initial) | Fragment 1 (message affiché) |
|----------------------|------------------------------|
| <img src="screens/pic1.png" width="200"> | <img src="screens/pic2.png" width="200"> |

| Fragment 2 (initial) | Fragment 2 (valeur modifiée) |
|----------------------|------------------------------|
| <img src="screens/pic3.png" width="200"> | <img src="screens/pic4.png" width="200"> |

## Fonctionnalités

- **Navigation dynamique** : bascule entre deux fragments sans recharger l'activité
- **Pile de retour (BackStack)** : retour arrière possible avec le bouton système
- **Premier fragment** : bouton qui modifie dynamiquement le texte affiché
- **Deuxième fragment** : SeekBar (0-100) avec affichage en temps réel de la valeur
- **Sauvegarde d'état** : la position de la SeekBar est conservée lors des rotations d'écran
- **Logs de cycle de vie** : affichage des états `onResume()` et `onPause()` dans la console

## Structure du projet

```
lab4_dev/
├── app/src/main/
│   ├── java/com.example.lab4_dev/
│   │   ├── MainActivity.java
│   │   ├── FirstFragment.java
│   │   └── SecondFragment.java
│   └── res/layout/
│       ├── activity_main.xml
│       ├── fragment_first.xml
│       └── fragment_second.xml
```

## Code source complet

### 1. Layout principal – `res/layout/activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">

    <!-- Barre de navigation entre fragments -->
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal">

        <Button
            android:id="@+id/actionOne"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Premier Fragment" />

        <Button
            android:id="@+id/actionTwo"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Deuxième Fragment" />
    </LinearLayout>

    <!-- Conteneur dynamique pour les fragments -->
    <FrameLayout
        android:id="@+id/screen_holder"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1" />
</LinearLayout>
```

### 2. Premier fragment – `res/layout/fragment_first.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center"
    android:orientation="vertical"
    android:padding="24dp">

    <TextView
        android:id="@+id/displayMessage"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Premier Fragment"
        android:textSize="20sp" />

    <Button
        android:id="@+id/greetButton"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Afficher message" />
</LinearLayout>
```

### 3. Deuxième fragment – `res/layout/fragment_second.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center"
    android:orientation="vertical"
    android:padding="24dp">

    <TextView
        android:id="@+id/currentValue"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Valeur actuelle : 0"
        android:textSize="20sp" />

    <SeekBar
        android:id="@+id/valueSlider"
        android:layout_width="250dp"
        android:layout_height="wrap_content"
        android:max="100" />
</LinearLayout>
```

### 4. Activité principale – `MainActivity.java`

```java
package com.example.lab4_dev;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button firstOption, secondOption;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        firstOption = findViewById(R.id.actionOne);
        secondOption = findViewById(R.id.actionTwo);

        // Affichage du premier fragment au démarrage
        if (savedInstanceState == null) {
            displayNewFragment(new FirstFragment(), false);
        }

        // Gestionnaires de clics
        firstOption.setOnClickListener(view -> displayNewFragment(new FirstFragment(), true));
        secondOption.setOnClickListener(view -> displayNewFragment(new SecondFragment(), true));
    }

    // Méthode générique pour changer de fragment
    private void displayNewFragment(Fragment targetFragment, boolean keepHistory) {
        FragmentManager fragmentController = getSupportFragmentManager();
        FragmentTransaction transition = fragmentController.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.screen_holder, targetFragment);

        if (keepHistory) {
            transition.addToBackStack(null); // Permet le retour arrière
        }

        transition.commit();
    }
}
```

### 5. Premier fragment – `FirstFragment.java`

```java
package com.example.lab4_dev;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class FirstFragment extends Fragment {

    private TextView outputLabel;
    private Button actionButton;

    public FirstFragment() {
        super(R.layout.fragment_first);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedData) {
        super.onViewCreated(view, savedData);
        
        outputLabel = view.findViewById(R.id.displayMessage);
        actionButton = view.findViewById(R.id.greetButton);

        actionButton.setOnClickListener(click -> 
            outputLabel.setText("Salut depuis le premier fragment !")
        );
    }

    // Logs du cycle de vie pour débogage
    @Override
    public void onResume() {
        super.onResume();
        android.util.Log.d("FirstFragment", "Le fragment est visible");
    }

    @Override
    public void onPause() {
        super.onPause();
        android.util.Log.d("FirstFragment", "Le fragment est caché");
    }
}
```

### 6. Deuxième fragment – `SecondFragment.java`

```java
package com.example.lab4_dev;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

public class SecondFragment extends Fragment {

    private TextView numericDisplay;
    private SeekBar sliderControl;
    private int currentNumber = 0;
    private static final String SAVED_NUMBER = "stored_value";

    public SecondFragment() {
        super(R.layout.fragment_second);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle previousState) {
        numericDisplay = view.findViewById(R.id.currentValue);
        sliderControl = view.findViewById(R.id.valueSlider);

        // Restauration de l'état après rotation
        if (previousState != null) {
            currentNumber = previousState.getInt(SAVED_NUMBER, 0);
            sliderControl.setProgress(currentNumber);
            numericDisplay.setText("Valeur actuelle : " + currentNumber);
        }

        // Écouteur de la barre de progression
        sliderControl.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override 
            public void onProgressChanged(SeekBar slider, int valeur, boolean userAction) {
                if (userAction) {
                    currentNumber = valeur;
                    numericDisplay.setText("Valeur actuelle : " + currentNumber);
                }
            }
            
            @Override 
            public void onStartTrackingTouch(SeekBar slider) {}
            
            @Override 
            public void onStopTrackingTouch(SeekBar slider) {}
        });
    }

    // Sauvegarde de l'état avant rotation
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(SAVED_NUMBER, currentNumber);
    }
}
```

## Comment exécuter l'application

1. **Créer un projet** Android Studio avec "Empty Views Activity"
2. **Nom du projet** : `lab4_dev`
3. **Langage** : Java
4. **API minimum** : 24 (Android 7.0)
5. **Remplacer** `activity_main.xml` par le code ci-dessus
6. **Créer** `fragment_first.xml` et `fragment_second.xml` dans `res/layout/`
7. **Remplacer** `MainActivity.java` par le code ci-dessus
8. **Créer** `FirstFragment.java` et `SecondFragment.java`
9. **Compiler** et exécuter sur émulateur ou appareil physique

## Fonctionnement

| Action | Résultat |
|--------|----------|
| Clic sur "Premier Fragment" | Affiche le fragment avec le texte "Premier Fragment" |
| Clic sur "Afficher message" | Le texte devient "Salut depuis le premier fragment !" |
| Clic sur "Deuxième Fragment" | Affiche le fragment avec la SeekBar et la valeur 0 |
| Glisser la SeekBar | Le texte affiche en temps réel la valeur choisie |
| Appui sur bouton Back | Retour au fragment précédent (grâce à addToBackStack) |
| Rotation de l'écran (Fragment 2) | La position de la SeekBar est restaurée automatiquement |

## Visualisation des logs (cycle de vie)

Pour observer le cycle de vie des fragments dans Logcat :

```
adb logcat | grep -E "FirstFragment|SecondFragment"
```

Ou filtrer dans Android Studio Logcat avec le tag `FirstFragment` ou `SecondFragment`.

## Points techniques abordés

| Concept | Explication |
|---------|-------------|
| **Fragment** | Partie réutilisable d'une interface avec son propre cycle de vie |
| **FragmentManager** | Contrôle l'ajout, le remplacement ou la suppression des fragments |
| **FragmentTransaction** | Représente une action atomique sur les fragments (add, replace, remove) |
| **addToBackStack()** | Permet de revenir au fragment précédent avec le bouton "Back" |
| **replace()** | Remplace le contenu du conteneur par un nouveau fragment |
| **onSaveInstanceState()** | Sauvegarde l'état avant destruction temporaire (rotation) |
| **onViewCreated()** | Idéal pour initialiser les composants après l'inflation de la vue |
| **SeekBar** | Widget de sélection de valeur avec `OnSeekBarChangeListener` |
| **FrameLayout** | Conteneur simple parfait pour l'hébergement de fragments |

## Différences entre add() et replace()

```java
// add() - superpose les fragments
ft.add(R.id.container, fragment);

// replace() - remplace complètement le contenu
ft.replace(R.id.container, fragment);
```

## Gestion du cycle de vie observée

```
D/FirstFragment: Le fragment est visible     (onResume)
D/FirstFragment: Le fragment est caché       (onPause)
D/SecondFragment: Le fragment est visible    (onResume après navigation)
```

---

**Auteur** : ELHEZZAM RANIA  
**Réalisé avec** : Android Studio sur MacOS Apple Silicon M2 (ARM-64 Native)  
**Projet** : `lab4_dev`
