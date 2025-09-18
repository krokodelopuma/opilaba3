import React from 'react';
import {Provider} from 'react-redux';
import {store} from '../redux/store';
import TimeDisplay from '../components/TimeDisplay';
import PointsTable from "../components/PointsTable";
import Graph from '../components/Graph';
import PointInputForm from "../components/PointInputFrom";
import Header from "../cap/Header";
import LogoutButton from "../authorizations/Logout";
import StatisticsPanel from "../authorizations/StatisticsPanel";


const Home = () => {

    return (
        <Provider store={store}>
            <h1 className="fancy-title">
                Проверка точек
            </h1>
            <div id="style-statistics" className="fancy-title-2">
                <StatisticsPanel/>
            </div>
            <LogoutButton/>
            {/* Контейнер для элементов в линию */}
            <div id="top-container" style={{display: 'flex', gap: '20px', flexWrap: 'wrap'}}>
                <div id="style-header">
                    <Header/>
                </div>


                <Graph/>

                {/*    <div id="time-container">*/}
                {/*    <TimeDisplay/>*/}
                {/*    </div>*/}

                <div id="formSubmit">
                    <PointInputForm/>
                </div>
            </div>

            {/* Последняя таблица остаётся под ними */}
            <div id="resultsTable" style={{marginTop: '20px'}}>
                <PointsTable/>
            </div>
        </Provider>
    );


};

export default Home;