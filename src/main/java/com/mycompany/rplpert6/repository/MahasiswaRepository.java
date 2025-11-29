/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.rplpert6.repository;

import com.mycompany.rplpert6.model.MahasiswaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author COKRO C.B.L
 */

@Repository
public interface MahasiswaRepository extends JpaRepository<MahasiswaModel, Integer> {
    
}
