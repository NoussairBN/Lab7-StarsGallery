package com.example.starsgallery.service;

import com.example.starsgallery.beans.Star;
import com.example.starsgallery.dao.IDao;
import java.util.ArrayList;
import java.util.List;

public class StarService implements IDao<Star> {
    private List<Star> stars;
    private static StarService instance;

    private StarService() {
        stars = new ArrayList<>();
        seed();
    }

    public static StarService getInstance() {
        if (instance == null) instance = new StarService();
        return instance;
    }

    private void seed() {
        // Les 7 favoris demandés
        stars.add(new Star("Cristiano Ronaldo", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/8/8c/Cristiano_Ronaldo_2018.jpg&w=300&h=300&fit=cover", 5.0f));
        stars.add(new Star("Lionel Messi", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/c/c1/Lionel_Messi_20180626.jpg&w=300&h=300&fit=cover", 4.9f));
        stars.add(new Star("Andrés Iniesta", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/6/67/Andr%C3%A9s_Iniesta.jpg&w=300&h=300&fit=cover", 4.9f));
        stars.add(new Star("Zinedine Zidane", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/f/f3/Zinedine_Zidane_by_Tasnim_03.jpg&w=300&h=300&fit=cover", 5.0f));
        stars.add(new Star("Mohamed Salah", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/4/4a/Mohamed_Salah_2018.jpg&w=300&h=300&fit=cover", 4.8f));
        stars.add(new Star("Pelé", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/5/54/Pele_by_John_Mathew_Smith.jpg&w=300&h=300&fit=cover", 5.0f));
        stars.add(new Star("Luis Suárez", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/6/6d/Luis_Su%C3%A1rez_2018.jpg&w=300&h=300&fit=cover", 4.9f));
        stars.add(new Star("Edinson Cavani", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/9/9f/Edinson_Cavani_2018_%28cropped%29.jpg&w=300&h=300&fit=cover", 4.8f));
        stars.add(new Star("Kylian Mbappé", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/thumb/6/66/Picture_with_Mbapp%C3%A9_%28cropped_and_rotated%29.jpg/500px-Picture_with_Mbapp%C3%A9_%28cropped_and_rotated%29.jpg&w=300&h=300&fit=cover", 4.9f));
        stars.add(new Star("Harry Kane", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/thumb/9/91/Harry_Kane_on_October_10%2C_2023.jpg/500px-Harry_Kane_on_October_10%2C_2023.jpg&w=300&h=300&fit=cover", 4.8f));
        stars.add(new Star("Luka Modrić", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/thumb/1/1b/Ofrenda_de_la_Liga_y_la_Champions-57-L.Mill%C3%A1n_%2852109310843%29_%28Luka_Modri%C4%87%29.jpg/500px-Ofrenda_de_la_Liga_y_la_Champions-57-L.Mill%C3%A1n_%2852109310843%29_%28Luka_Modri%C4%87%29.jpg&w=300&h=300&fit=cover", 4.9f));
        stars.add(new Star("Neymar Jr", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/b/bb/Neymar_Jr._with_Al_Hilal%2C_3_October_2023_-_03_%28cropped%29.jpg&w=300&h=300&fit=cover", 4.8f));
        stars.add(new Star("Erling Haaland", "https://images.weserv.nl/?url=upload.wikimedia.org/wikipedia/commons/thumb/7/71/Erling_Haaland_June_2025.jpg/500px-Erling_Haaland_June_2025.jpg&w=300&h=300&fit=cover", 4.9f));
    }

    @Override public boolean create(Star o) { return stars.add(o); }

    @Override public boolean update(Star o) {
        for (Star s : stars) {
            if (s.getId() == o.getId()) {
                s.setName(o.getName());
                s.setImg(o.getImg());
                s.setRating(o.getRating());
                return true;
            }
        }
        return false;
    }

    @Override public boolean delete(Star o) { return stars.remove(o); }

    @Override public Star findById(int id) {
        for (Star s : stars) if (s.getId() == id) return s;
        return null;
    }

    @Override public List<Star> findAll() { return stars; }
}