import React, { useState } from 'react';
import { Provider } from 'react-redux';
import { store } from '../redux/store';
import TimeDisplay from '../components/TimeDisplay';


import LoginForm from './LoginForm';
import RegisterForm from './RegisterForm';
import Header from "../cap/Header";

const Authorization = () => {
    const [isLogin, setIsLogin] = useState(true);

    return (
        <Provider store={store}>
            <div id = "style">
            <Header />
            </div>
            <div id="time-container">
                <TimeDisplay/>
            </div>

            <div className="authorization-container">
                <div className="form-wrapper">
                    <h2 className="blue-title">
                        Веб - <br /> программирование
                    </h2>
                    {/* карточка */}
                    <div className="student-card">
                        <h3>Информация о студенте</h3>
                        <p>Имя: Тимур Белик</p>
                        <p>Группа: Р3214</p>
                        <p>Вариант: 321466</p>
                    </div>

                    <div className="form-header">
                        <div className="form-header">
                            {/*<h2>{isLogin ? 'Login' : 'Register'}</h2>*/}

                            <div className="tab-switch">
                                <button id='sign-in'
                                    className={isLogin ? 'active' : ''}
                                    onClick={() => setIsLogin(true)}
                                >
                                    Вход
                                </button>
                                <button id='sign-up'
                                    className={!isLogin ? 'active' : ''}
                                    onClick={() => setIsLogin(false)}
                                >
                                    Регистрация
                                </button>
                            </div>
                        </div>

                        {/*<h2>{isLogin ? 'Login' : 'Register'}</h2>*/}
                    {/*    <button*/}
                    {/*        className="toggle-button"*/}
                    {/*        onClick={() => setIsLogin(!isLogin)}*/}
                    {/*    >*/}
                    {/*        {isLogin ? 'Перейти к регистрации' : 'Перейти ко входу'}*/}
                    {/*    </button>*/}
                    </div>
                    {isLogin ? <LoginForm/> : <RegisterForm/>}
                </div>

            </div>
        </Provider>
    );
};

export default Authorization;