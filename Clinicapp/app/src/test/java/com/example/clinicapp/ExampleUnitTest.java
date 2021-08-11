package com.example.clinicapp;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.when;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(MockitoJUnitRunner.class)
public class ExampleUnitTest {
    @Mock
    LoginView view;
    @Mock
    LoginModel model;
    @Test
    public void testPresenter1(){
        //patient with correct pw
        when(view.getPasswordInput()).thenReturn("pw");
        when(view.getUsernameInput()).thenReturn("username");
        when(model.isPatientFound("username","pw")).thenReturn(true);
        LoginPresenter p=new LoginPresenter(view,model);
        p.login(false);
        InOrder order = inOrder(view,model);
        order.verify(view).getUsernameInput();
        order.verify(view).getPasswordInput();
        order.verify(model).isPatientFound("username","pw");
        order.verify(view).moveLoggedinPage();
    }
    @Test
    public void testPresenter2(){
        //patient with wrong pw
        when(view.getPasswordInput()).thenReturn("pw2");
        when(view.getUsernameInput()).thenReturn("username");
        when(model.isPatientFound("username","pw2")).thenReturn(false);
        when(model.isPatientFound("username","pw")).thenReturn(true);
        LoginPresenter p=new LoginPresenter(view,model);
        p.login(false);
        InOrder order = inOrder(view,model);
        order.verify(view).getUsernameInput();
        order.verify(view).getPasswordInput();
        order.verify(model).isPatientFound("username","pw2");
        order.verify(view).displayWrong();
    }
    @Test
    public void testPresenter3(){
        //doctor with correct pw
        when(view.getPasswordInput()).thenReturn("pw");
        when(view.getUsernameInput()).thenReturn("username");
        when(model.isDoctorFound("username","pw")).thenReturn(true);
        LoginPresenter p=new LoginPresenter(view,model);
        p.login(true);
        InOrder order = inOrder(view,model);
        order.verify(view).getUsernameInput();
        order.verify(view).getPasswordInput();
        order.verify(model).isDoctorFound("username","pw");
        order.verify(view).moveLoggedinPage();
    }
    @Test
    public void testPresenter4(){
        //doctor with wrong pw
        when(view.getPasswordInput()).thenReturn("pw2");
        when(view.getUsernameInput()).thenReturn("username");
        when(model.isDoctorFound("username","pw2")).thenReturn(false);
        when(model.isDoctorFound("username","pw")).thenReturn(true);
        LoginPresenter p=new LoginPresenter(view,model);
        p.login(true);
        InOrder order = inOrder(view,model);
        order.verify(view).getUsernameInput();
        order.verify(view).getPasswordInput();
        order.verify(model).isDoctorFound("username","pw2");
        order.verify(view).displayWrong();
    }
}